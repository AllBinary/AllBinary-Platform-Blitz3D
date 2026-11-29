; jpackage org.allbinary.animation.image
; jclass SetColorProcessor extends ModifierBaseProcessor
Global SetColorProcessor__sinit% = 0
Global SetColorProcessor__sv_instanceC% = 0
Function SetColorProcessor__sget_instanceC%()
    SetColorProcessor__clinit()
    Return SetColorProcessor__sv_instanceC
    Return 0
End Function
Function SetColorProcessor__sset_instanceC%(v%)
    SetColorProcessor__clinit()
    SetColorProcessor__sv_instanceC = v
    Return v
    Return 0
End Function
Function SetColorProcessor__clinit%()
    If (SetColorProcessor__sinit <> 0) Then
        Return 0
    EndIf
    SetColorProcessor__sinit = 1
    ModifierBaseProcessor__clinit()
    SetColorProcessor__sv_instanceC = SetColorProcessor__new_0()
    Return 0
    Return 0
End Function
Function SetColorProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SetColorProcessor__init_0%(this%)
    ModifierBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SetColorProcessor__initFields(this)
    Return 0
End Function
Function SetColorProcessor__new_0%()
    Local this%
    SetColorProcessor__clinit()
    this = jnew(jcid_SetColorProcessor, jsize_SetColorProcessor)
    SetColorProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SetColorProcessor__s_getInstance_0%()
    SetColorProcessor__clinit()
    Return SetColorProcessor__sget_instanceC()
    Return 0
    Return 0
End Function
Function SetColorProcessor__m_updateColor_5__pOOOIO%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_index%, p_basicColor%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_index%, l_basicColor%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_index = p_index
    l_basicColor = p_basicColor
    jm_setColor_4__hOOIO(l_imageModifierUtil, l_originalImage, l_imageToShow, l_index, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

