; jpackage org.allbinary.input.media.image.capture
; jclass CapturedImageWorkerResultsEvent extends AllBinaryEventObject
; jfield CapturedImageWorkerResultsEvent frame bufferedImage
Global CapturedImageWorkerResultsEvent__sinit% = 0
Function CapturedImageWorkerResultsEvent__clinit%()
    If (CapturedImageWorkerResultsEvent__sinit <> 0) Then
        Return 0
    EndIf
    CapturedImageWorkerResultsEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__init_3%(this%, p_anyType%, p_frame%, p_bufferedImage%)
    Local l_anyType%, l_frame%, l_bufferedImage%
    l_anyType = p_anyType
    l_frame = p_frame
    l_bufferedImage = p_bufferedImage
    AllBinaryEventObject__init_1(this, l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CapturedImageWorkerResultsEvent__initFields(this)
    CapturedImageWorkerResultsEvent__uset_frame(this, l_frame)
    jm_setBufferedImage_1__hO(this, l_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__new_3%(p_anyType%, p_frame%, p_bufferedImage%)
    Local this%
    CapturedImageWorkerResultsEvent__clinit()
    this = jnew(jcid_CapturedImageWorkerResultsEvent, jsize_CapturedImageWorkerResultsEvent)
    CapturedImageWorkerResultsEvent__init_3(this, p_anyType, p_frame, p_bufferedImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__m_getBufferedImage_0%(this%)
    Return CapturedImageWorkerResultsEvent__uget_bufferedImage(this)
    Return 0
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__m_setBufferedImage_1__pO%(this%, p_bufferedImage%)
    Local l_bufferedImage%
    l_bufferedImage = p_bufferedImage
    CapturedImageWorkerResultsEvent__uset_bufferedImage(this, l_bufferedImage)
    Return 0
    Return 0
End Function
Function CapturedImageWorkerResultsEvent__m_getFrame_0%(this%)
    Return CapturedImageWorkerResultsEvent__uget_frame(this)
    Return 0
    Return 0
End Function

