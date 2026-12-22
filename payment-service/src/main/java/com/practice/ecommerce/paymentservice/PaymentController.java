package com.practice.ecommerce.paymentservice;
import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import org.springframework.web.server.ResponseStatusException; import java.util.*; import java.math.BigDecimal; import java.time.Instant; import java.util.concurrent.ConcurrentHashMap;
@RestController @RequestMapping("/payments") public class PaymentController {
 private final Map<String,Map<String,Object>> payments=new ConcurrentHashMap<>();
 @PostMapping("/simulate") @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> simulate(@RequestBody Map<String,Object> b){if(b.get("orderId")==null||b.get("amount")==null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"orderId and amount required");BigDecimal amount;try{amount=new BigDecimal(b.get("amount").toString());}catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"amount must be numeric");}if(amount.signum()<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"amount must be positive");var p=new LinkedHashMap<String,Object>();p.put("id",UUID.randomUUID().toString());p.put("orderId",b.get("orderId"));p.put("amount",amount);p.put("status","SIMULATED_SUCCESS");p.put("createdAt",Instant.now().toString());payments.put((String)p.get("id"),p);return p;}
 @GetMapping public Collection<Map<String,Object>> list(){return payments.values();}
 @GetMapping("/{id}") public Map<String,Object> get(@PathVariable String id){var p=payments.get(id);if(p==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found");return p;}
}
