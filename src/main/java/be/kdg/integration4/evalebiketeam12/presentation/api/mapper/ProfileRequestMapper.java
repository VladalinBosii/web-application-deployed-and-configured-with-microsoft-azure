package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.ProfileRequest;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ProfileRequestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)

public interface ProfileRequestMapper {
    @Mapping(source = "profile.id", target = "profileId")
    @Mapping(source = "profile.email", target = "email")
    @Mapping(source = "profile.firstName", target = "firstName")
    @Mapping(source = "profile.lastName", target = "lastName")
    @Mapping(source="requestDate", target="date")
    ProfileRequestDto toDto(ProfileRequest model);
    List<ProfileRequestDto> toDto(List<ProfileRequest> model);
}
