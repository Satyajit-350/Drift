import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
                // Supabase email links (confirm sign-up, reset password) arrive as drift://auth-callback
                .onOpenURL { url in MainViewControllerKt.handleAuthDeeplink(url: url) }
        }
    }
}