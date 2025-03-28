package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopListDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BikeShopListMapper {
    BikeShopListDto toBikeShopDto(BikeShop bikeShop);
    List<BikeShopListDto> toBikeShopDtoList(List<BikeShop> bikeShops);
}
