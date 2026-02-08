package com.example.transport.controller;

import com.example.transport.domain.Bus;
import com.example.transport.service.BusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/buses")
public class BusController {

    private BusService service = new BusService();
    ;

    @GetMapping("/buses")
    public List<Bus> getAll() {
        return service.getAllBuses();
    }

    @PostMapping
    public void addBus(@RequestBody Bus bus) {
        service.addBus(bus.getNumber(), bus.getCapacity(), bus.getRoute());
    }

    @PutMapping("/{id}/capacity")
    public void updateCapacity(@PathVariable int id, @RequestBody Bus bus) {
        service.updateCapacity(id, bus.getCapacity());
    }

    @PutMapping("/{id}/number")
    public void updateNumber(@PathVariable int id, @RequestBody Bus bus) {
        service.updateNumber(id, bus.getNumber());
    }

    @PutMapping("/{id}/route")
    public void updateRoute(@PathVariable int id, @RequestBody Bus bus) {
        service.updateRoute(id, bus.getRoute());
    }

    @DeleteMapping("/{id}")
    public void deleteBus(@PathVariable int id) {
        service.deleteBus(id);
    }
}
