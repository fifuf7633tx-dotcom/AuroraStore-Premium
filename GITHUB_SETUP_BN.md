# GitHub দিয়ে অ্যাপ বিল্ড করার নিয়ম

1. GitHub-এ নতুন repository বানান (যেমন `AuroraStore-Premium`)।
2. এই ফোল্ডারের ভেতরের সব ফাইল আপলোড/পুশ করুন:
   ```bash
   git init && git add . && git commit -m "Premium design"
   git branch -M main
   git remote add origin https://github.com/<আপনার-নাম>/AuroraStore-Premium.git
   git push -u origin main
   ```
3. repository-র **Actions** ট্যাবে `Build APK` ওয়ার্কফ্লো নিজে চলবে (৮–১৫ মিনিট)।
4. শেষ হলে রান খুলে নিচে **Artifacts → AuroraStore-premium-debug** থেকে APK ডাউনলোড করুন।
5. রিলিজ APK: `git tag v1.0.0 && git push --tags` — GitHub Releases-এ APK আসবে।
   নিজের সাইনিংয়ের জন্য Secrets দিন: `KEYSTORE_BASE64`, `KEY_ALIAS`, `KEY_PASSWORD`।

## ডিজাইনে কী বদলানো হয়েছে
- নতুন প্রিমিয়াম রঙ: গাঢ় ইনডিগো-ভায়োলেট + শ্যাম্পেন-গোল্ড অ্যাকসেন্ট
- গভীরতার জন্য স্তরভিত্তিক surface রঙ, মিডনাইট ডার্ক থিম
- বড় গোলাকার কোণ (১২–৩২dp) এবং পরিশীলিত টাইপোগ্রাফি
- Material You (ডাইনামিক কালার) ডিফল্টে বন্ধ — সেটিংস থেকে চালু করা যায়

ফাইল: `compose/theme/Color.kt`, `Type.kt`, `Theme.kt`, `res/values*/themes.xml`
