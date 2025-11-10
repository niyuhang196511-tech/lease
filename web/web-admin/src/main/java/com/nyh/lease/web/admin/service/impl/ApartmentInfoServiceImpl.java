package com.nyh.lease.web.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nyh.lease.common.exception.LeaseException;
import com.nyh.lease.common.result.ResultEnum;
import com.nyh.lease.model.entity.*;
import com.nyh.lease.model.enums.ItemType;
import com.nyh.lease.web.admin.dto.apartment.ApartmentQueryDTO;
import com.nyh.lease.web.admin.mapper.ApartmentInfoMapper;
import com.nyh.lease.web.admin.mapper.RoomInfoMapper;
import com.nyh.lease.web.admin.service.*;
import com.nyh.lease.web.admin.dto.apartment.ApartmentSubmitDTO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentDetailVO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentItemVO;
import com.nyh.lease.web.admin.vo.fee.FeeValueVO;
import com.nyh.lease.web.admin.vo.graph.GraphVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓信息 Service 实现类
 */
@Service
public class ApartmentInfoServiceImpl extends ServiceImpl<ApartmentInfoMapper, ApartmentInfo> implements ApartmentInfoService {

    @Autowired
    private ApartmentInfoMapper apartmentInfoMapper;

    @Autowired
    private ApartmentFacilityService apartmentFacilityService;

    @Autowired
    private ApartmentLabelService apartmentLabelService;

    @Autowired
    private GraphInfoService graphInfoService;

    @Autowired
    private ApartmentFeeValueService apartmentFeeValueService;

    @Autowired
    private RoomInfoMapper roomInfoMapper;

    @Autowired
    private ProvinceInfoService provinceInfoService;

    @Autowired
    private CityInfoService cityInfoService;

    @Autowired
    private DistrictInfoService districtInfoService;

    /**
     * 保存或更新公寓信息
     *
     * @param apartmentSubmitDTO 公寓信息提交对象
     */
    @Override
    public void saveOrUpdateApartmentInfo(ApartmentSubmitDTO apartmentSubmitDTO) {
        // 封装省市区的名称
        apartmentSubmitDTO.setProvinceName(provinceInfoService.getById(apartmentSubmitDTO.getProvinceId())
                .getName());
        apartmentSubmitDTO.setCityName(cityInfoService.getById(apartmentSubmitDTO.getCityId())
                .getName());
        apartmentSubmitDTO.setDistrictName(districtInfoService.getById(apartmentSubmitDTO.getDistrictId())
                .getName());

        Long apartmentId = apartmentSubmitDTO.getId();
        boolean isUpdate = apartmentId != null;

        // 对于修改来说，需要先删除关联的子表数据，然后再插入新的子表数据

        if (isUpdate) {
            // 删除关联的子表数据
            // 删除公寓配套信息
            apartmentFacilityService.removeByApartmentId(apartmentId);

            // 删除公寓标签信息
            apartmentLabelService.removeByApartmentId(apartmentId);

            // 删除公寓杂费信息
            apartmentFeeValueService.removeByApartmentId(apartmentId);

            // 删除公寓图片信息
            graphInfoService.removeGraphByItemIdAndItemType(apartmentId, ItemType.APARTMENT);
        }

        // 保存或者根棍主表数据：公寓信息表
        super.saveOrUpdate(apartmentSubmitDTO);


        // 保存关联的子表数据
        // 保存公寓配套信息
        List<Long> facilityInfoIds = apartmentSubmitDTO.getFacilityInfoIds();
        if (!CollectionUtils.isEmpty(facilityInfoIds)) {
            List<ApartmentFacility> apartmentFacilityList = facilityInfoIds.stream()
                    .map(facilityId -> ApartmentFacility.builder()
                            .apartmentId(apartmentSubmitDTO.getId())
                            .facilityId(facilityId)
                            .build())
                    .toList();
            apartmentFacilityService.saveBatch(apartmentFacilityList);
        }

        // 保存公寓标签信息
        List<Long> labelIds = apartmentSubmitDTO.getLabelIds();
        if (!CollectionUtils.isEmpty(labelIds)) {
            List<ApartmentLabel> apartmentLabelList = labelIds.stream()
                    .map(labelId -> ApartmentLabel.builder()
                            .apartmentId(apartmentSubmitDTO.getId())
                            .labelId(labelId)
                            .build())
                    .toList();
            apartmentLabelService.saveBatch(apartmentLabelList);
        }

        // 保存公寓杂费信息
        List<Long> feeValueIds = apartmentSubmitDTO.getFeeValueIds();
        if (!CollectionUtils.isEmpty(feeValueIds)) {
            List<ApartmentFeeValue> apartmentFeeValueList = feeValueIds.stream()
                    .map(feeValueId -> ApartmentFeeValue.builder()
                            .apartmentId(apartmentSubmitDTO.getId())
                            .feeValueId(feeValueId)
                            .build())
                    .toList();
            apartmentFeeValueService.saveBatch(apartmentFeeValueList);
        }

        // 保存公寓图片信息
        List<GraphVO> graphVoList = apartmentSubmitDTO.getGraphVoList();
        if (!CollectionUtils.isEmpty(graphVoList)) {
            List<GraphInfo> graphInfoList = graphVoList.stream()
                    .map(graphVO -> GraphInfo.builder()
                            .itemId(apartmentSubmitDTO.getId())
                            .itemType(ItemType.APARTMENT)
                            .name(graphVO.getName())
                            .url(graphVO.getUrl())
                            .build())
                    .toList();
            graphInfoService.saveBatch(graphInfoList);
        }
    }

    @Override
    public IPage<ApartmentItemVO> pageApartmentItemByQuery(IPage<ApartmentItemVO> page,
                                                           ApartmentQueryDTO apartmentQueryDTO) {
        return apartmentInfoMapper.pageApartmentItemByQuery(page, apartmentQueryDTO);
    }

    /**
     * 获取公寓详情通过ID
     *
     * @param apartmentId 公寓ID
     * @return 公寓详情视图对象
     */
    @Override
    public ApartmentDetailVO getApartmentDetailById(Long apartmentId) {

        // 查询公寓信息
        ApartmentInfo apartmentInfo = super.getById(apartmentId);

        if (apartmentInfo == null) {
            return null;
        }

        // 保存公寓配套信息
        List<FacilityInfo> facilityInfoList =
                apartmentFacilityService.findFacilityInfoByItemIdAndItemType(apartmentId, ItemType.APARTMENT);

        // 保存公寓标签信息
        List<LabelInfo> labelInfoList =
                apartmentLabelService.findLabelInfoByItemIdAndItemType(apartmentId, ItemType.APARTMENT);

        // 保存公寓杂费信息
        List<FeeValueVO> feeValueVOList = apartmentFeeValueService.findFeeValueByItemId(apartmentId);

        // 保存公寓图片信息
        List<GraphVO> graphInfoList =
                graphInfoService.findGraphInfoByItemIdAndItemType(apartmentId, ItemType.APARTMENT);

        ApartmentDetailVO apartmentDetailVO = new ApartmentDetailVO();
        BeanUtils.copyProperties(apartmentInfo, apartmentDetailVO);

        apartmentDetailVO.setGraphVOList(graphInfoList);
        apartmentDetailVO.setFacilityInfoList(facilityInfoList);
        apartmentDetailVO.setLabelInfoList(labelInfoList);
        apartmentDetailVO.setFeeValueVOList(feeValueVOList);

        return apartmentDetailVO;
    }

    /**
     * 根据ID删除公寓信息
     *
     * @param apartmentId 公寓ID
     */
    @Override
    public void removeApartmentById(Long apartmentId) {
        // 判断是否有公寓存在
        long count =
                roomInfoMapper.selectCount(new LambdaQueryWrapper<RoomInfo>().eq(RoomInfo::getApartmentId, apartmentId));
        if (count > 0) {
            throw new LeaseException(ResultEnum.DELETE_ERROR);
        }

        // 删除公寓信息
        super.removeById(apartmentId);

        // 删除关联的子表数据
        // 删除公寓配套信息
        apartmentFacilityService.removeByApartmentId(apartmentId);

        // 删除公寓标签信息
        apartmentLabelService.removeByApartmentId(apartmentId);

        // 删除公寓杂费信息
        apartmentFeeValueService.removeByApartmentId(apartmentId);

        // 删除公寓图片信息
        graphInfoService.removeGraphByItemIdAndItemType(apartmentId, ItemType.APARTMENT);
    }
}
