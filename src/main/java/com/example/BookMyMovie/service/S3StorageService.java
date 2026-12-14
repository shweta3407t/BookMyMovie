package com.example.BookMyMovie.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.BookMyMovie.models.Movie;

import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.EncryptionTypeMismatchException;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.InvalidRequestException;
import software.amazon.awssdk.services.s3.model.InvalidWriteOffsetException;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.model.TooManyPartsException;

@Service
public class S3StorageService {

   String endpoint;
   String bucketName;
   S3Client s3Client;

   public S3StorageService(S3Client s3Client,
         @Value("${minio.endpoint}") String endpoint,
         @Value("${minio.bucket-name}") String bucketName

   ) {
      this.bucketName = bucketName;
      this.s3Client = s3Client;
      this.endpoint = endpoint;
   }

   // upload poster
   @Transactional
   public String uploadFile(MultipartFile file, String uniqueOriginalFileName)
         throws InvalidRequestException, InvalidWriteOffsetException, TooManyPartsException,
         EncryptionTypeMismatchException, S3Exception, AwsServiceException, SdkClientException, IOException {

      PutObjectRequest putObjectAclRequest = PutObjectRequest.builder()
            .bucket(bucketName)
            .key(uniqueOriginalFileName)
            .contentType(file.getContentType())
            .build();

      s3Client.putObject(putObjectAclRequest, RequestBody.fromBytes(file.getBytes()));

      return endpoint + "/" + bucketName + "/" + uniqueOriginalFileName;
   }

   // display poster
   @Transactional
   public ResponseBytes<GetObjectResponse> displayMoviePoster(String key) {
      GetObjectRequest getObjectRequest = GetObjectRequest.builder()
            .bucket(bucketName)
            .key(key)
            .build();

      return s3Client.getObjectAsBytes(getObjectRequest);
   }

   // delete poster
   @Transactional
   public void deleteMoviePoster(String key) {

      System.out.println("value of key" + key);
      s3Client.deleteObject(DeleteObjectRequest.builder().bucket(bucketName)
            .key(key)
            .build());
   }

   // All delete poster
   @Transactional
   public void deleteAllMoviePoster(List<Movie> listOfMovie) {
      if (listOfMovie == null || listOfMovie.isEmpty())
         return;

      listOfMovie.forEach(movie -> {
         String thumbnailFileName = movie.getPosterThumbnailUrl()
               .substring(movie.getPosterThumbnailUrl().lastIndexOf("/") + 1);
         deleteMoviePoster(thumbnailFileName);

      });

   }

}
