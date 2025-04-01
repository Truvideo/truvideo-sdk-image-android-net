using Android.Runtime;
using Java.Interop;

namespace TruVideoImageAndroidBinding;

[Register("com.truvideo.image.ImageCallback")]
public interface IImageCallback : IJavaObject, IDisposable
{
    [Export("onSuccess")]
    void OnSuccess(string result);

    [Export("onFailure")]
    void OnFailure(string error);
}