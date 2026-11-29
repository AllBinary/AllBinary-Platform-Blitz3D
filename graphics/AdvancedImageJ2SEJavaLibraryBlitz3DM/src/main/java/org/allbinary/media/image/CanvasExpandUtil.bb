; jpackage org.allbinary.media.image
; jclass CanvasExpandUtil extends Object
; jfield CanvasExpandUtil logUtil stringUtil
Global CanvasExpandUtil__sinit% = 0
Global CanvasExpandUtil__sv_instance% = 0
Function CanvasExpandUtil__sget_instance%()
    CanvasExpandUtil__clinit()
    Return CanvasExpandUtil__sv_instance
    Return 0
End Function
Function CanvasExpandUtil__sset_instance%(v%)
    CanvasExpandUtil__clinit()
    CanvasExpandUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CanvasExpandUtil__clinit%()
    If (CanvasExpandUtil__sinit <> 0) Then
        Return 0
    EndIf
    CanvasExpandUtil__sinit = 1
    Object__clinit()
    CanvasExpandUtil__sv_instance = CanvasExpandUtil__new_0()
    Return 0
    Return 0
End Function
Function CanvasExpandUtil__initFields%(this%)
    CanvasExpandUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasExpandUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasExpandUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CanvasExpandUtil__initFields(this)
    Return 0
End Function
Function CanvasExpandUtil__new_0%()
    Local this%
    CanvasExpandUtil__clinit()
    this = jnew(jcid_CanvasExpandUtil, jsize_CanvasExpandUtil)
    CanvasExpandUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasExpandUtil__s_getInstance_0%()
    CanvasExpandUtil__clinit()
    Return CanvasExpandUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CanvasExpandUtil__m_process_4__pOIIO%(this%, p_imageProcessorInput%, p_increaseX%, p_increaseY%, p_visitor%)
    Local l_imageProcessorInput%, l_increaseX%, l_increaseY%, l_visitor%, l_imageUtil%, l_bufferedImageArray%
    Local l_subBufferedImageArray%, l_size%, l_bufferedImage%, l_index%, jfirst_N69664%
    l_imageProcessorInput = p_imageProcessorInput
    l_increaseX = p_increaseX
    l_increaseY = p_increaseY
    l_visitor = p_visitor
    l_imageUtil = ImageUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_subBufferedImageArray = jr_newArray(jr_alen(l_bufferedImageArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_bufferedImageArray)
    l_bufferedImage = 0
    l_index = 0
    jfirst_N69664 = 1
    Repeat
        If (Not jfirst_N69664) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69664 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_subBufferedImageArray, l_index, jm_createBufferedImage_4__hOIIZ(l_imageUtil, l_bufferedImage, (jm_getWidth_0(l_bufferedImage) + l_increaseX), (jm_getHeight_0(l_bufferedImage) + l_increaseY), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_visit_3__hOSI(l_visitor, jr_aget(l_subBufferedImageArray, l_index), jgetf_EMPTY_STRING(CanvasExpandUtil__uget_stringUtil(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

