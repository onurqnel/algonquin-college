package algonquin.cst2335.onel0001;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;

// Survives configuration changes; holds the currently selected message
public class ChatRoomViewModel extends ViewModel {
    private final MutableLiveData<ArrayList<ChatMessage>> messages = new MutableLiveData<>();

    public MutableLiveData<ArrayList<ChatMessage>> getMessages() {
        return messages;
    }

    public MutableLiveData<ChatMessage> selectedMessage = new MutableLiveData<>();
}
