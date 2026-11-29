; jpackage org.allbinary.media.image
; jclass CanvasTrimUtil extends Object
; jfield CanvasTrimUtil logUtil stringUtil
Global CanvasTrimUtil__sinit% = 0
Global CanvasTrimUtil__sv_instance% = 0
Function CanvasTrimUtil__sget_instance%()
    CanvasTrimUtil__clinit()
    Return CanvasTrimUtil__sv_instance
    Return 0
End Function
Function CanvasTrimUtil__sset_instance%(v%)
    CanvasTrimUtil__clinit()
    CanvasTrimUtil__sv_instance = v
    Return v
    Return 0
End Function
Function CanvasTrimUtil__clinit%()
    If (CanvasTrimUtil__sinit <> 0) Then
        Return 0
    EndIf
    CanvasTrimUtil__sinit = 1
    Object__clinit()
    CanvasTrimUtil__sv_instance = CanvasTrimUtil__new_0()
    Return 0
    Return 0
End Function
Function CanvasTrimUtil__initFields%(this%)
    CanvasTrimUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasTrimUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasTrimUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CanvasTrimUtil__initFields(this)
    Return 0
End Function
Function CanvasTrimUtil__new_0%()
    Local this%
    CanvasTrimUtil__clinit()
    this = jnew(jcid_CanvasTrimUtil, jsize_CanvasTrimUtil)
    CanvasTrimUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasTrimUtil__s_getInstance_0%()
    CanvasTrimUtil__clinit()
    Return CanvasTrimUtil__sget_instance()
    Return 0
    Return 0
End Function
Function CanvasTrimUtil__m_process_6__pOIIIIO%(this%, p_imageProcessorInput%, p_cutCanvasFromLeftReduction%, p_cutCanvasFromTopReduction%, p_cutCanvasFromRightReduction%, p_cutCanvasFromBottomReduction%, p_visitor%)
    Local l_imageProcessorInput%, l_cutCanvasFromLeftReduction%, l_cutCanvasFromTopReduction%
    Local l_cutCanvasFromRightReduction%, l_cutCanvasFromBottomReduction%, l_visitor%, l_bufferedImageArray%
    Local l_subBufferedImageArray%, l_size%, l_bufferedImage%, l_index%, jfirst_N67711%
    l_imageProcessorInput = p_imageProcessorInput
    l_cutCanvasFromLeftReduction = p_cutCanvasFromLeftReduction
    l_cutCanvasFromTopReduction = p_cutCanvasFromTopReduction
    l_cutCanvasFromRightReduction = p_cutCanvasFromRightReduction
    l_cutCanvasFromBottomReduction = p_cutCanvasFromBottomReduction
    l_visitor = p_visitor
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
    jfirst_N67711 = 1
    Repeat
        If (Not jfirst_N67711) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67711 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_bufferedImage = jr_aget(l_bufferedImageArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_subBufferedImageArray, l_index, jm_getSubimage_4__hIIUU(l_bufferedImage, l_cutCanvasFromLeftReduction, l_cutCanvasFromTopReduction, ((jm_getWidth_0(l_bufferedImage) - l_cutCanvasFromLeftReduction) - l_cutCanvasFromRightReduction), ((jm_getHeight_0(l_bufferedImage) - l_cutCanvasFromTopReduction) - l_cutCanvasFromBottomReduction)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_visit_3__hOSI(l_visitor, jr_aget(l_subBufferedImageArray, l_index), jgetf_EMPTY_STRING(CanvasTrimUtil__uget_stringUtil(this)), l_index)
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

