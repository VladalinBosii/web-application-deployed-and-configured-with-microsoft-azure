package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeShopMapper {
    BikeShopDto toBikeShopDto(BikeShop bikeShop);
    List<BikeShopDto> toBikeShopDtoList(List<BikeShop> bikeShops);
}
