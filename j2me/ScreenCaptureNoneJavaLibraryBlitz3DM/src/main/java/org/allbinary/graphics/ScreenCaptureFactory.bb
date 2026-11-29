; jpackage org.allbinary.graphics
; jclass ScreenCaptureFactory extends Object
Global ScreenCaptureFactory__sinit% = 0
Global ScreenCaptureFactory__sv_instance% = 0
Function ScreenCaptureFactory__sget_instance%()
    ScreenCaptureFactory__clinit()
    Return ScreenCaptureFactory__sv_instance
    Return 0
End Function
Function ScreenCaptureFactory__sset_instance%(v%)
    ScreenCaptureFactory__clinit()
    ScreenCaptureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenCaptureFactory__clinit%()
    If (ScreenCaptureFactory__sinit <> 0) Then
        Return 0
    EndIf
    ScreenCaptureFactory__sinit = 1
    Object__clinit()
    ScreenCaptureFactory__sv_instance = ScreenCaptureNoneFactory__s_getInstance_0()
    Return 0
    Return 0
End Function
Function ScreenCaptureFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenCaptureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenCaptureFactory__initFields(this)
    Return 0
End Function
Function ScreenCaptureFactory__new_0%()
    Local this%
    ScreenCaptureFactory__clinit()
    this = jnew(jcid_ScreenCaptureFactory, jsize_ScreenCaptureFactory)
    ScreenCaptureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenCaptureFactory__s_getInstance_0%()
    ScreenCaptureFactory__clinit()
    Return ScreenCaptureFactory__sget_instance()
    Return 0
    Return 0
End Function

