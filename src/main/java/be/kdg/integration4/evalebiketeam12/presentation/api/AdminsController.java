package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateAdminDto;
import be.kdg.integration4.evalebiketeam12.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admins")
public class AdminsController {
    private final AdminService adminService;
    public AdminsController(AdminService adminService) {
        this.adminService = adminService;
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
    public ResponseEntity<Void> updateBoardGame(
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
