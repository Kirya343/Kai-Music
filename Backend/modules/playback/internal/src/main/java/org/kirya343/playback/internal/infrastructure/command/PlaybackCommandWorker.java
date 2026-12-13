package org.kirya343.playback.internal.infrastructure.command;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.internal.application.command.ChangeTrack;
import org.kirya343.playback.internal.application.command.PlaybackCommand;
import org.kirya343.playback.internal.application.command.UpdatePlayback;
import org.kirya343.playback.internal.application.service.QueueService;
import org.kirya343.playback.internal.domain.dto.PlaybackTarget;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorker;
import org.kirya343.playback.internal.infrastructure.streaming.playback.worker.PlaybackStreamWorkerManager;
import org.kirya343.playback.internal.infrastructure.streaming.user.worker.UserStreamWorkerManager;
import org.kirya343.playlist.internal.datasource.model.QueueItem;
import org.kirya343.playlist.internal.datasource.repository.QueueItemRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j 
@RequiredArgsConstructor
public class PlaybackCommandWorker {

    private final QueueService queueService;
    private final QueueItemRepository queueItemRepository;
    private final PlaybackStreamWorkerManager playbackStreamWorkerManager;
    private final UserStreamWorkerManager audioStreamWorkerManager;

    @EventListener 
    public void handle(PlaybackCommand cmd) {

        UserAuthData authData = cmd.user();

        PlaybackStreamWorker playbackWorker;
        
        if (cmd.target() != null) {
            playbackWorker = playbackStreamWorkerManager.get(cmd.target());
        } else {
            log.debug("UserName", authData.name());
            playbackWorker = audioStreamWorkerManager
                .get(authData.sub())
                .getSubscribedWorker();
        }

        if (playbackWorker == null) {
            log.debug("PlaybackWorker is null, cannot apply command");
            return;
        }

        switch (cmd) {
            case UpdatePlayback c -> { 

                playbackWorker.applyState(c.state());
            }
            case ChangeTrack c -> {

                try {
                    QueueItem entry = getSuitableTrack(
                        c, playbackWorker.getTarget()
                    );

                    playbackWorker.changeTrack(entry, cmd.user().name());

                } catch (EntityNotFoundException e) {
                    log.warn("No suitable track found. Stopping playback scheduler.");
                    playbackWorker.stop();
                }

            }
            default -> throw new RuntimeException("Введена неверная команда");
        };
    }

    private QueueItem getSuitableTrack(
        ChangeTrack cmd, 
        PlaybackTarget target
    ) throws IllegalStateException {

        QueueItem entry = null;

        switch (cmd.changing()) {
            case "prev":

                entry = queueService.prevTrack(target);

                break;

            case "next":

                entry = queueService.nextTrack(target);
                
                break;
        
            default:

                try {

                    log.debug("Getting QueueEntry by {}", cmd.changing());

                    Long entryId = Long.parseLong(cmd.changing());

                    entry = queueItemRepository.findByIdWithAudio(entryId).orElseThrow();

                } catch (NumberFormatException e) {
                    throw e;
                }
                
                break;
        }

        return entry;
    }
}
