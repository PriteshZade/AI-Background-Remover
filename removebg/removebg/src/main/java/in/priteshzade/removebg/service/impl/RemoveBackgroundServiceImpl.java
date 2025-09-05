package in.priteshzade.removebg.service.impl;

import in.priteshzade.removebg.client.ClipdropClient;
import in.priteshzade.removebg.service.RemoveBackgroundService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class RemoveBackgroundServiceImpl implements RemoveBackgroundService {

    @Value("${clipdrop.apikey}")
    private String apiKey;

    private final ClipdropClient clipdropClient;

    public RemoveBackgroundServiceImpl(ClipdropClient clipdropClient) {
        this.clipdropClient = clipdropClient;
    }
    
    @Override
    public byte[] removeBackground(MultipartFile file) {
        return clipdropClient.removeBackground(file, apiKey);
    }
}
