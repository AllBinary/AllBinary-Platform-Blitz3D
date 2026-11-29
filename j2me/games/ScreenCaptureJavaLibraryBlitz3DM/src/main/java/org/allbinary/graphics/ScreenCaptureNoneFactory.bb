; jpackage org.allbinary.graphics
; jclass ScreenCaptureNoneFactory extends Object
Global ScreenCaptureNoneFactory__sinit% = 0
Global ScreenCaptureNoneFactory__sv_instance% = 0
Function ScreenCaptureNoneFactory__sget_instance%()
    ScreenCaptureNoneFactory__clinit()
    Return ScreenCaptureNoneFactory__sv_instance
    Return 0
End Function
Function ScreenCaptureNoneFactory__sset_instance%(v%)
    ScreenCaptureNoneFactory__clinit()
    ScreenCaptureNoneFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenCaptureNoneFactory__clinit%()
    If (ScreenCaptureNoneFactory__sinit <> 0) Then
        Return 0
    EndIf
    ScreenCaptureNoneFactory__sinit = 1
    Object__clinit()
    ScreenCaptureNoneFactory__sv_instance = ScreenCapture__new_0()
    Return 0
    Return 0
End Function
Function ScreenCaptureNoneFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenCaptureNoneFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenCaptureNoneFactory__initFields(this)
    Return 0
End Function
Function ScreenCaptureNoneFactory__new_0%()
    Local this%
    ScreenCaptureNoneFactory__clinit()
    this = jnew(jcid_ScreenCaptureNoneFactory, jsize_ScreenCaptureNoneFactory)
    ScreenCaptureNoneFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenCaptureNoneFactory__s_getInstance_0%()
    ScreenCaptureNoneFactory__clinit()
    Return ScreenCaptureNoneFactory__sget_instance()
    Return 0
    Return 0
End Function

