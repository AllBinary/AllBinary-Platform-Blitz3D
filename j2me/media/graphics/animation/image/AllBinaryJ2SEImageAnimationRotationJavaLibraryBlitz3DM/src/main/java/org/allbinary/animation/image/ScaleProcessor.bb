; jpackage org.allbinary.animation.image
; jclass ScaleProcessor extends ScaleBaseProcessor
; jfield ScaleProcessor logUtil commonStrings imageScaleUtil
Global ScaleProcessor__sinit% = 0
Global ScaleProcessor__sv_instanceC% = 0
Function ScaleProcessor__sget_instanceC%()
    ScaleProcessor__clinit()
    Return ScaleProcessor__sv_instanceC
    Return 0
End Function
Function ScaleProcessor__sset_instanceC%(v%)
    ScaleProcessor__clinit()
    ScaleProcessor__sv_instanceC = v
    Return v
    Return 0
End Function
Function ScaleProcessor__clinit%()
    If (ScaleProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScaleProcessor__sinit = 1
    ScaleBaseProcessor__clinit()
    ScaleProcessor__sv_instanceC = ScaleProcessor__new_0()
    Return 0
    Return 0
End Function
Function ScaleProcessor__initFields%(this%)
    ScaleProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScaleProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScaleProcessor__uset_imageScaleUtil(this, ImageScaleUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScaleProcessor__init_0%(this%)
    ScaleBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScaleProcessor__initFields(this)
    Return 0
End Function
Function ScaleProcessor__new_0%()
    Local this%
    ScaleProcessor__clinit()
    this = jnew(jcid_ScaleProcessor, jsize_ScaleProcessor)
    ScaleProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScaleProcessor__s_getInstance_0%()
    ScaleProcessor__clinit()
    Return ScaleProcessor__sget_instanceC()
    Return 0
    Return 0
End Function
Function ScaleProcessor__m_update_8__pOAAIDDDD%(this%, p_originalImage%, p_originalImageArray%, p_ximageToShowArray%, p_unused%, p_scaleX%, p_scaleY%, p_maxScaleX%, p_maxScaleY%)
    Local l_originalImage%, l_originalImageArray%, l_ximageToShowArray%, l_unused%, l_scaleX%
    Local l_scaleY%, l_maxScaleX%, l_maxScaleY%, jt_0%, l_e%
    l_originalImage = p_originalImage
    l_originalImageArray = p_originalImageArray
    l_ximageToShowArray = p_ximageToShowArray
    l_unused = p_unused
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    Repeat
        jm_scale2_8__hOAAIDDDD(ScaleProcessor__uget_imageScaleUtil(this), l_originalImage, l_originalImageArray, l_ximageToShowArray, l_unused, l_scaleX, l_scaleY, l_maxScaleX, l_maxScaleY)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ScaleProcessor__uget_logUtil(this), jgetf_EXCEPTION(ScaleProcessor__uget_commonStrings(this)), this, jgetf_UPDATE(ScaleProcessor__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

