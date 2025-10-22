package com.pm.billing_service.grpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;


@GrpcService
public class BillingGrpcService extends BillingServiceImplBase{

	private static final Logger Log =LoggerFactory.getLogger(BillingGrpcService.class);
	@Override
	public void createBillingAccount(billing.BillingRequest billingRequest , 
			StreamObserver<BillingResponse> responseObserver)
	{
		Log.info("Create Billing acount request recieved {}",billingRequest.toString());
		
		
		BillingResponse response=BillingResponse.newBuilder()
									.setAccountId("12345").setStatus("Active").build();
		
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
}
