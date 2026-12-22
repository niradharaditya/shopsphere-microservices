package com.practice.ecommerce.notificationservice;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.*; import java.util.concurrent.ConcurrentHashMap;
@RestController @RequestMapping("/notifications") public class NotificationController {
 private final Map<String,Map<String,Object>> data=new ConcurrentHashMap<>();
 @GetMapping public Collection<Map<String,Object>> list(){return data.values();}
 @GetMapping("/{id}") public Map<String,Object> get(@PathVariable String id){var x=data.get(id);if(x==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Not found");return x;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> create(@RequestBody Map<String,Object> body){if(body==null||body.isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Body required");var x=new LinkedHashMap<String,Object>(body);x.put("id",UUID.randomUUID().toString());x.put("createdAt",java.time.Instant.now().toString());data.put((String)x.get("id"),x);return x;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable String id){if(data.remove(id)==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Not found");}
}
