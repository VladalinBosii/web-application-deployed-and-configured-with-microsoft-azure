package be.kdg.integration4.evalebiketeam12.presentation.api.mapper;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ProfileDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProfileMapper {
    ProfileDto toProfileDto(Profile profile);
    List<ProfileDto> toProfileDtoList(List<Profile> profiles);
}
