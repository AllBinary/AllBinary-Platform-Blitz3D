; jpackage org.allbinary.input.media.image.capture
; jclass ProcessingFrameIndexFactory extends Object
Global ProcessingFrameIndexFactory__sinit% = 0
Global ProcessingFrameIndexFactory__sv_currentFrame% = 0
Function ProcessingFrameIndexFactory__sget_currentFrame%()
    ProcessingFrameIndexFactory__clinit()
    Return ProcessingFrameIndexFactory__sv_currentFrame
    Return 0
End Function
Function ProcessingFrameIndexFactory__sset_currentFrame%(v%)
    ProcessingFrameIndexFactory__clinit()
    ProcessingFrameIndexFactory__sv_currentFrame = v
    Return v
    Return 0
End Function
Function ProcessingFrameIndexFactory__clinit%()
    If (ProcessingFrameIndexFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProcessingFrameIndexFactory__sinit = 1
    Object__clinit()
    ProcessingFrameIndexFactory__sv_currentFrame = 0
    Return 0
    Return 0
End Function
Function ProcessingFrameIndexFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProcessingFrameIndexFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProcessingFrameIndexFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProcessingFrameIndexFactory__new_0%()
    Local this%
    ProcessingFrameIndexFactory__clinit()
    this = jnew(jcid_ProcessingFrameIndexFactory, jsize_ProcessingFrameIndexFactory)
    ProcessingFrameIndexFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProcessingFrameIndexFactory__s_next_0%()
    ProcessingFrameIndexFactory__clinit()
    Return (ProcessingFrameIndexFactory__sset_currentFrame((ProcessingFrameIndexFactory__sget_currentFrame() + 1)) - 1)
    Return 0
    Return 0
End Function

