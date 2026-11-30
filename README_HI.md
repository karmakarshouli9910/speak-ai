# My Voice AI — Android starter project

यह पहला Android source project है। इसमें:
- हिंदी और बंगाली भाषा चयन
- फोन के Android Text-to-Speech engine की उपलब्ध आवाज़ों में चयन
- SPEAK NOW से स्पीकर पर बोलना
- WAV ऑडियो बनाकर Android Share menu से WhatsApp/Facebook/Instagram आदि पर साझा करना

## APK बनाने के लिए
1. कंप्यूटर पर Android Studio इंस्टॉल करें।
2. इस ZIP को extract करके Android Studio में `MyVoiceAI_Android_Project` फ़ोल्डर खोलें।
3. Gradle sync पूरा होने दें।
4. फोन को USB से जोड़ें या emulator चलाएँ।
5. **Build > Build Bundle(s) / APK(s) > Build APK(s)** चुनें।
6. APK आम तौर पर `app/build/outputs/apk/debug/app-debug.apk` में बनेगा।

## आवाज़ की जानकारी
ऐप Android के Text-to-Speech engine का उपयोग करता है। बेहतर online voice के लिए फोन में Google Speech Services / Speech Recognition & Synthesis (Text-to-Speech) को अपडेट करें और Hindi तथा Bengali voice data डाउनलोड करें। Android हर डिवाइस पर male voice की गारंटी नहीं देता; उपलब्ध आवाज़ें Voice सूची में दिखाई देंगी। जिस आवाज़ का नाम male दर्शाता हो, ऐप उसे प्राथमिकता से चुनने की कोशिश करता है, लेकिन आवाज़ का लिंग engine द्वारा दिए गए नाम पर निर्भर है।

## महत्वपूर्ण सीमा
यह starter version ऑडियो फाइल को सामान्य audio attachment के रूप में शेयर करता है। WhatsApp के अंदर native microphone-recorded Voice Note की तरह सीधे भेजना Android की सामान्य share सुविधा से सुनिश्चित नहीं किया जा सकता। भेजने से पहले WhatsApp में attachment की पुष्टि करें।

यह प्रोजेक्ट किसी AI cloud API key के बिना चलता है; प्राकृतिक आवाज़ की गुणवत्ता आपके फोन के TTS engine और डाउनलोड की गई voice पर निर्भर करेगी।

## मोबाइल से GitHub Actions द्वारा APK बनाना
1. GitHub पर मुफ्त अकाउंट बनाकर नया public या private repository बनाएं।
2. इस ZIP को extract करें और उसके अंदर की सभी फाइलें (छिपा `.github` फ़ोल्डर सहित) repository में अपलोड करें।
3. Repository में Actions टैब खोलें।
4. बाईं ओर "Build My Voice AI APK" चुनें और "Run workflow" दबाएं।
5. Build पूरा होने पर workflow run खोलें। नीचे Artifacts में `MyVoiceAI-debug-apk` डाउनलोड करें।
6. ZIP artifact extract करें; उसमें `app-debug.apk` मिलेगा। इसे Android पर खोलकर install करें।
नोट: GitHub account और internet चाहिए। Android में browser से desktop site चुनने पर Actions controls आसानी से दिख सकते हैं।
