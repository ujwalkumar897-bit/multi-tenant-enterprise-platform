package com.portfolio.platform;
import java.util.*;import java.util.concurrent.atomic.AtomicLong;import jakarta.validation.Valid;import jakarta.validation.constraints.NotBlank;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/tenants/{tenantId}/assets") public class AssetController{
 public record CreateAsset(@NotBlank String name,@NotBlank String assetTag){} private final Map<String,List<Asset>> store=new HashMap<>();private final AtomicLong ids=new AtomicLong();
 @GetMapping public synchronized List<Asset> list(@PathVariable String tenantId){return List.copyOf(store.getOrDefault(tenantId,List.of()));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public synchronized Asset create(@PathVariable String tenantId,@Valid @RequestBody CreateAsset body){if(tenantId.isBlank())throw new IllegalArgumentException("tenantId required");var a=new Asset(ids.incrementAndGet(),tenantId,body.name(),body.assetTag());store.computeIfAbsent(tenantId,k->new ArrayList<>()).add(a);return a;}
}
