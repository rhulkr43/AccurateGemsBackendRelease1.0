package server.monitoring.monitoring.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import server.monitoring.monitoring.service.PortMonitorService;

@RestController
@RequestMapping("/server")
public class ServerController {
	
	@Autowired
	private PortMonitorService portMonitorService;
	
	 @GetMapping("/validatePorts")
	    public Map<String, String> validatePorts() {
	       return portMonitorService.validatePorts();
	    }

}
