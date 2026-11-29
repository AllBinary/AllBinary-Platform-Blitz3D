; jpackage org.allbinary.animation.image
; jclass ScaleBaseProcessor extends Object
Global ScaleBaseProcessor__sinit% = 0
Global ScaleBaseProcessor__sv_instance% = 0
Function ScaleBaseProcessor__sget_instance%()
    ScaleBaseProcessor__clinit()
    Return ScaleBaseProcessor__sv_instance
    Return 0
End Function
Function ScaleBaseProcessor__sset_instance%(v%)
    ScaleBaseProcessor__clinit()
    ScaleBaseProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function ScaleBaseProcessor__clinit%()
    If (ScaleBaseProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScaleBaseProcessor__sinit = 1
    Object__clinit()
    ScaleBaseProcessor__sv_instance = ScaleBaseProcessor__new_0()
    Return 0
    Return 0
End Function
Function ScaleBaseProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScaleBaseProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScaleBaseProcessor__initFields(this)
    Return 0
End Function
Function ScaleBaseProcessor__new_0%()
    Local this%
    ScaleBaseProcessor__clinit()
    this = jnew(jcid_ScaleBaseProcessor, jsize_ScaleBaseProcessor)
    ScaleBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScaleBaseProcessor__s_getInstance_0%()
    ScaleBaseProcessor__clinit()
    Return ScaleBaseProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function ScaleBaseProcessor__m_update_8__pOAAIDDDD%(this%, p_originalImage%, p_originalImageArray%, p_imageToShowArray%, p_index%, p_scaleX%, p_scaleY%, p_maxScaleX%, p_maxScaleY%)
    Local l_originalImage%, l_originalImageArray%, l_imageToShowArray%, l_index%, l_scaleX%
    Local l_scaleY%, l_maxScaleX%, l_maxScaleY%
    l_originalImage = p_originalImage
    l_originalImageArray = p_originalImageArray
    l_imageToShowArray = p_imageToShowArray
    l_index = p_index
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    Return 0
    Return 0
End Function

