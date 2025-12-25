import SwiftUI
import shared

class PostViewModelWrapper: ObservableObject {
    let viewModel: PostViewModel

    @Published var state: UiState = UiState.Loading()

    init(viewModel: PostViewModel = ViewModelFactory.createPostViewModel()) {
        self.viewModel = viewModel

        // Observe StateFlow from KMP
        viewModel.uiState.collect { value in
            DispatchQueue.main.async {
                self.state = value
            }
        }

        viewModel.loadPosts()
    }
}
