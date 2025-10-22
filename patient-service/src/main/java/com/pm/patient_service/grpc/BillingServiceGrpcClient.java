package com.pm.patient_service.grpc;

import org.apache.commons.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;


@Service
public class BillingServiceGrpcClient {
	private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;
	
	private static final Logger Log =LoggerFactory.getLogger(BillingServiceGrpcClient.class);
	public BillingServiceGrpcClient(
			@Value("${billing.service.address:localhost}") String serverAddress,
			@Value("${billing.service.grpc.port:9001}")	int serverPort
			)
	{
		Log.info("Connecting to BIlling Service GRPC service at{}:{]",serverAddress,serverPort);
		
		ManagedChannel channel=ManagedChannelBuilder.forAddress(serverAddress, serverPort).usePlaintext().build();
		
		blockingStub = BillingServiceGrpc.newBlockingStub(channel);
	}
	
	
	public BillingResponse createBillingAccount(String PatientId,String name,String email)
	{
		BillingRequest request=BillingRequest.newBuilder().setPatientId(PatientId).setName(name).setEmail(email).build();
		
		BillingResponse response = blockingStub.createBillingAccount(request);
		
		Log.info("recieved respionse from GRPC{}",response);
		
		return response;
	}
	
}
