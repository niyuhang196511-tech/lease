package com.nyh.lease.web.admin.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.web.admin.dto.apartment.ApartmentQueryDTO;
import com.nyh.lease.web.admin.dto.apartment.ApartmentSubmitDTO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentDetailVO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentItemVO;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓信息 Service
 */
public interface ApartmentInfoService extends IService<ApartmentInfo> {
    /**
     * 保存或更新公寓信息
     *
     * @param apartmentSubmitDTO 公寓信息提交对象
     */
    void saveOrUpdateApartmentInfo(ApartmentSubmitDTO apartmentSubmitDTO);

    /**
     * 分页查询公寓列表通过查询条件
     *
     * @param page               分页对象
     * @param apartmentQueryDTO  公寓查询条件对象
     * @return 分页后的公寓列表视图对象
     */
    IPage<ApartmentItemVO> pageApartmentItemByQuery(IPage<ApartmentItemVO> page, ApartmentQueryDTO apartmentQueryDTO);

    /**
     * 获取公寓详情通过ID
     * @param apartmentId 公寓ID
     * @return 公寓详情视图对象
     */
    ApartmentDetailVO getApartmentDetailById(Long apartmentId);

    /**
     * 根据ID删除公寓信息
     * @param apartmentId 公寓ID
     */
    void removeApartmentById(Long apartmentId);
}
