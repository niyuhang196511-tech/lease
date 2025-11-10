package com.nyh.lease.web.admin.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nyh.lease.model.entity.ApartmentInfo;
import com.nyh.lease.web.admin.dto.apartment.ApartmentQueryDTO;
import com.nyh.lease.web.admin.vo.apartment.ApartmentItemVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author 28304
 * @date 2025/11/5
 * @description 公寓信息 Mapper
 */
public interface ApartmentInfoMapper extends BaseMapper<ApartmentInfo> {
    IPage<ApartmentItemVO> pageApartmentItemByQuery(IPage<ApartmentItemVO> page, ApartmentQueryDTO apartmentQueryDTO);
}
