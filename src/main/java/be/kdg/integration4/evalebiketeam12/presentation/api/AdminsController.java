package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.AdminDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateAdminDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.AdminMapper;
import be.kdg.integration4.evalebiketeam12.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
public class AdminsController {
    private final AdminService adminService;
    private final AdminMapper adminMapper;
    public AdminsController(AdminService adminService, AdminMapper adminMapper) {
        this.adminService = adminService;
        this.adminMapper = adminMapper;
    }

    @GetMapping
    public ResponseEntity<List<AdminDto>> getAllAdmins() {
        var admins= adminService.getAllAdminsWithBikeShop();
        if(admins.isEmpty()) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(adminMapper.toAdminDtoList(admins));
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable long id) {
        var admin=adminService.getAdminById(id);
        if (admin.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            adminService.deleteAdmin(id);
            return ResponseEntity.noContent().build();
        }
    }
    @PatchMapping("{id}")
    public ResponseEntity<Void> updateAdmin(
            @PathVariable long id,
            @RequestBody @Valid UpdateAdminDto adminDto) {
        if (adminService.changeAdmin(
                id, adminDto.email(), adminDto.firstName(), adminDto.lastName(), adminDto.bikeShopId())) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
