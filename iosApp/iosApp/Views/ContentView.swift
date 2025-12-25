import SwiftUI
import shared

struct ContentView: View {
    @StateObject var vm = PostViewModelWrapper()

    var body: some View {
        switch vm.state {
        case is UiStateLoading:
            ProgressView()
        case let success as UiStateSuccess:
            List(success.posts, id: \.id) { post in
                Text(post.title)
            }
        case let error as UiStateError:
            Text(error.message)
                .foregroundColor(.red)
        default:
            EmptyView()
        }
    }
}
