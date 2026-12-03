package  com.example;


import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;



@Component
public class OrderClient{
    private final RestClient restClient;

    public OrderClient(RestClient restClient){
        this.restClient = restClient;
    }


    public List<OrderVal> fetchOrders(){
        return restClient.get().uri("/api/v1/orders").retrieve().body(new ParameterizedTypeReference<List<OrderVal>>() {});
    }

    public OrderVal createOrder(OrderVal orderInfo) {
        return restClient.post()
                .uri("/api/v1/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .body(orderInfo)
                .retrieve()
                .body(OrderVal.class);
    }





}