package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.model.entity.*;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.dto.room.RoomQueryDTO;
import com.nyh.lease.web.admin.dto.room.RoomSubmitDTO;
import com.nyh.lease.web.admin.mapper.RoomInfoMapper;
import com.nyh.lease.web.admin.service.*;
import com.nyh.lease.web.admin.vo.attr.AttrValueVO;
import com.nyh.lease.web.admin.vo.graph.GraphVO;
import com.nyh.lease.web.admin.vo.room.RoomDetailVO;
import com.nyh.lease.web.admin.vo.room.RoomItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/6
 * @description 房间信息 Service 实现类
 */
@Service
public class RoomInfoServiceImpl extends ServiceImpl<RoomInfoMapper, RoomInfo> implements RoomInfoService {
    @Autowired
    private RoomInfoMapper roomInfoMapper;

    @Autowired
    private GraphInfoService graphInfoService;

    @Autowired
    private RoomAttrValueService roomAttrValueService;

    @Autowired
    private RoomFacilityService roomFacilityService;

    @Autowired
    private RoomLabelService roomLabelService;

    @Autowired
    private RoomPaymentTypeService roomPaymentTypeService;

    @Autowired
    private RoomLeaseTermService roomLeaseTermService;

    @Autowired
    private ApartmentInfoService apartmentInfoService;


    /**
     * 保存或更新房间信息
     *
     * @param roomSubmitDTO 房间提交信息 DTO
     */
    @Override
    public void saveOrUpdateRoom(RoomSubmitDTO roomSubmitDTO) {
        // 判断是更新还是保存
        boolean isUpdate = roomSubmitDTO.getId() != null;
        super.saveOrUpdate(roomSubmitDTO);
        Long roomId = roomSubmitDTO.getId();

        if (!isUpdate) {
            // 删除图片列表
            graphInfoService.removeGraphByItemIdAndItemType(roomId, ItemType.ROOM);

            // 删除属性信息列表
            roomAttrValueService.removeByRoomId(roomId);

            // 删除配套信息列表
            roomFacilityService.removeByRoomId(roomId);

            // 删除标签信息列表
            roomLabelService.removeByRoomId(roomId);

            // 删除支付方式信息列表
            roomPaymentTypeService.removeByRoomId(roomId);

            // 删除租期信息列表
            roomLeaseTermService.removeByRoomId(roomId);
        }

        // 保存图片列表
        List<GraphVO> graphVOList = roomSubmitDTO.getGraphVOList();
        if (!CollectionUtils.isEmpty(graphVOList)) {
            graphInfoService.saveBatch(graphVOList.stream()
                    .map(graphVO -> GraphInfo.builder()
                            .name(graphVO.getName())
                            .itemType(ItemType.ROOM)
                            .itemId(roomId)
                            .url(graphVO.getUrl())
                            .build())
                    .toList());
        }

        // 保存属性信息列表
        List<Long> attrValueIds = roomSubmitDTO.getAttrValueIds();
        if (!CollectionUtils.isEmpty(attrValueIds)) {
            roomAttrValueService.saveBatch(attrValueIds.stream()
                    .map(attrValueId -> RoomAttrValue.builder()
                            .attrValueId(attrValueId)
                            .roomId(roomId)
                            .build())
                    .toList());
        }

        // 保存配套信息
        List<Long> facilityInfoIds = roomSubmitDTO.getFacilityInfoIds();
        if (!CollectionUtils.isEmpty(facilityInfoIds)) {
            roomFacilityService.saveBatch(facilityInfoIds.stream()
                    .map(facilityInfoId -> RoomFacility.builder()
                            .facilityId(facilityInfoId)
                            .roomId(roomId)
                            .build())
                    .toList());
        }

        // 保存标签信息列表
        List<Long> labelInfoIds = roomSubmitDTO.getLabelInfoIds();
        if (!CollectionUtils.isEmpty(labelInfoIds)) {
            roomLabelService.saveBatch(labelInfoIds.stream()
                    .map(labelInfoId -> RoomLabel.builder()
                            .labelId(labelInfoId)
                            .roomId(roomId)
                            .build())
                    .toList());
        }

        // 保存支付方式列表
        List<Long> paymentIds = roomSubmitDTO.getPaymentIds();
        if (!CollectionUtils.isEmpty(paymentIds)) {
            roomPaymentTypeService.saveBatch(paymentIds.stream()
                    .map(paymentId -> RoomPaymentType.builder()
                            .paymentTypeId(paymentId)
                            .roomId(roomId)
                            .build())
                    .toList());
        }

        // 保存租期信息列表
        List<Long> leaseTermIds = roomSubmitDTO.getLeaseTermIds();
        if (!CollectionUtils.isEmpty(leaseTermIds)) {
            roomLeaseTermService.saveBatch(leaseTermIds.stream()
                    .map(leaseTermId -> RoomLeaseTerm.builder()
                            .leaseTermId(leaseTermId)
                            .roomId(roomId)
                            .build())
                    .toList());
        }
    }

    /**
     * 根据查询条件分页查询房间信息
     *
     * @param page         分页对象
     * @param roomQueryDTO 房间查询 DTO
     */
    @Override
    public IPage<RoomItemVO> pageRoomItemByQuery(IPage<RoomItemVO> page, RoomQueryDTO roomQueryDTO) {
        return roomInfoMapper.pageRoomItemByQuery(page, roomQueryDTO);
    }

    /**
     * 根据房间ID查询房间详情信息
     *
     * @param id 房间ID
     * @return 房间详情 VO
     */
    @Override
    public RoomDetailVO getDetailById(Long id) {

        RoomInfo roomInfo = roomInfoMapper.selectById(id);

        if (roomInfo == null) {
            return null;
        }

        // 所属公寓信息
        ApartmentInfo apartmentInfo = apartmentInfoService.getById(roomInfo.getApartmentId());

        // 图片列表
        List<GraphVO> graphVOList = graphInfoService.findGraphInfoByItemIdAndItemType(id, ItemType.ROOM);

        // 属性信息列表
        List<AttrValueVO> attrValueVOList = roomAttrValueService.findAttrValueVOListByRoomId(id);

        // 配套信息列表
        List<FacilityInfo> facilityInfoList = roomFacilityService.findFacilityInfoListByRoomId(id);

        // 标签信息列表
        List<LabelInfo> labelInfoList = roomLabelService.findLabelInfoListByRoomId(id);

        // 支付方式列表
        List<PaymentType> paymentTypeList = roomPaymentTypeService.findPaymentTypeListByRoomId(id);

        // 可选租期列表
        List<LeaseTerm> leaseTermList = roomLeaseTermService.findLeaseTermListByRoomId(id);

        RoomDetailVO roomDetailVO = new RoomDetailVO();
        BeanUtils.copyProperties(roomInfo, roomDetailVO);
        roomDetailVO.setApartmentInfo(apartmentInfo);
        roomDetailVO.setGraphVOList(graphVOList);
        roomDetailVO.setAttrValueVOList(attrValueVOList);
        roomDetailVO.setFacilityInfoList(facilityInfoList);
        roomDetailVO.setLabelInfoList(labelInfoList);
        roomDetailVO.setPaymentTypeList(paymentTypeList);
        roomDetailVO.setLeaseTermList(leaseTermList);

        return roomDetailVO;
    }

    /**
     * 根据房间ID删除房间信息
     *
     * @param id 房间ID
     */
    @Override
    public void removeRoomById(Long id) {
        // 删除图片列表
        graphInfoService.removeGraphByItemIdAndItemType(id, ItemType.ROOM);

        // 删除属性信息列表
        roomAttrValueService.removeByRoomId(id);

        // 删除配套信息列表
        roomFacilityService.removeByRoomId(id);

        // 删除标签信息列表
        roomLabelService.removeByRoomId(id);

        // 删除支付方式信息列表
        roomPaymentTypeService.removeByRoomId(id);

        // 删除租期信息列表
        roomLeaseTermService.removeByRoomId(id);

        roomInfoMapper.deleteById(id);
    }
}