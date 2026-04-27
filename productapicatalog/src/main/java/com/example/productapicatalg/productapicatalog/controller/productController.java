
package com.example.productapicatalg.productapicatalog.Dtoresponse;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class productController {
    private final service ser;
    public productController(service ser)
    {
        this.ser=ser;
    }
    @PostMapping("/getprodtct")
    public prodcutreponse getProduct(@RequestBody Productentity entity)
    {
        return ser.price();
    }
    

}
