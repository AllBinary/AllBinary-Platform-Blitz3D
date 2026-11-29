; jpackage org.allbinary.animation.image
; jclass AlphaProcessor extends ModifierBaseProcessor
Global AlphaProcessor__sinit% = 0
Global AlphaProcessor__sv_instanceC% = 0
Function AlphaProcessor__sget_instanceC%()
    AlphaProcessor__clinit()
    Return AlphaProcessor__sv_instanceC
    Return 0
End Function
Function AlphaProcessor__sset_instanceC%(v%)
    AlphaProcessor__clinit()
    AlphaProcessor__sv_instanceC = v
    Return v
    Return 0
End Function
Function AlphaProcessor__clinit%()
    If (AlphaProcessor__sinit <> 0) Then
        Return 0
    EndIf
    AlphaProcessor__sinit = 1
    ModifierBaseProcessor__clinit()
    AlphaProcessor__sv_instanceC = AlphaProcessor__new_0()
    Return 0
    Return 0
End Function
Function AlphaProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AlphaProcessor__init_0%(this%)
    ModifierBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AlphaProcessor__initFields(this)
    Return 0
End Function
Function AlphaProcessor__new_0%()
    Local this%
    AlphaProcessor__clinit()
    this = jnew(jcid_AlphaProcessor, jsize_AlphaProcessor)
    AlphaProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AlphaProcessor__s_getInstance_0%()
    AlphaProcessor__clinit()
    Return AlphaProcessor__sget_instanceC()
    Return 0
    Return 0
End Function
Function AlphaProcessor__m_updateAlpha_5__pOOOII%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_index%, p_alpha%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_index%, l_alpha%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_index = p_index
    l_alpha = p_alpha
    jm_setAlpha_4__hOOII(l_imageModifierUtil, l_originalImage, l_imageToShow, l_index, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

