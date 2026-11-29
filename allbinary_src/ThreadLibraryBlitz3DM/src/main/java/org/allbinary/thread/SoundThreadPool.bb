; jpackage org.allbinary.thread
; jclass SoundThreadPool extends Object
Global SoundThreadPool__sinit% = 0
Global SoundThreadPool__sv_instance% = 0
Function SoundThreadPool__sget_instance%()
    SoundThreadPool__clinit()
    Return SoundThreadPool__sv_instance
    Return 0
End Function
Function SoundThreadPool__sset_instance%(v%)
    SoundThreadPool__clinit()
    SoundThreadPool__sv_instance = v
    Return v
    Return 0
End Function
Function SoundThreadPool__clinit%()
    If (SoundThreadPool__sinit <> 0) Then
        Return 0
    EndIf
    SoundThreadPool__sinit = 1
    Object__clinit()
    SoundThreadPool__sv_instance = ThreadPool__new_3(jr_str(jls_9d07e0e08af7f96c), 1, ThreadPool__sget_NORMAL_PRIORITY())
    Return 0
    Return 0
End Function
Function SoundThreadPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function SoundThreadPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SoundThreadPool__initFields(this)
    Return 0
End Function
Function SoundThreadPool__new_0%()
    Local this%
    SoundThreadPool__clinit()
    this = jnew(jcid_SoundThreadPool, jsize_SoundThreadPool)
    SoundThreadPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SoundThreadPool__s_getInstance_0%()
    SoundThreadPool__clinit()
    Return SoundThreadPool__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_9d07e0e08af7f96c "Sound"

