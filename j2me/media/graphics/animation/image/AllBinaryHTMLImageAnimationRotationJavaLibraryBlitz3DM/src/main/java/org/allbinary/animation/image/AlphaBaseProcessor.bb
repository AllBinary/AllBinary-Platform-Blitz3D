; jpackage org.allbinary.animation.image
; jclass AlphaBaseProcessor extends Object
Global AlphaBaseProcessor__sinit% = 0
Global AlphaBaseProcessor__sv_instance% = 0
Function AlphaBaseProcessor__sget_instance%()
    AlphaBaseProcessor__clinit()
    Return AlphaBaseProcessor__sv_instance
    Return 0
End Function
Function AlphaBaseProcessor__sset_instance%(v%)
    AlphaBaseProcessor__clinit()
    AlphaBaseProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function AlphaBaseProcessor__clinit%()
    If (AlphaBaseProcessor__sinit <> 0) Then
        Return 0
    EndIf
    AlphaBaseProcessor__sinit = 1
    Object__clinit()
    AlphaBaseProcessor__sv_instance = AlphaBaseProcessor__new_0()
    Return 0
    Return 0
End Function
Function AlphaBaseProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AlphaBaseProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AlphaBaseProcessor__initFields(this)
    Return 0
End Function
Function AlphaBaseProcessor__new_0%()
    Local this%
    AlphaBaseProcessor__clinit()
    this = jnew(jcid_AlphaBaseProcessor, jsize_AlphaBaseProcessor)
    AlphaBaseProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AlphaBaseProcessor__s_getInstance_0%()
    AlphaBaseProcessor__clinit()
    Return AlphaBaseProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function AlphaBaseProcessor__m_setAlpha_4__pOOOI%(this%, p_imageModifierUtil%, p_originalImage%, p_imageToShow%, p_alpha%)
    Local l_imageModifierUtil%, l_originalImage%, l_imageToShow%, l_alpha%
    l_imageModifierUtil = p_imageModifierUtil
    l_originalImage = p_originalImage
    l_imageToShow = p_imageToShow
    l_alpha = p_alpha
    Return 0
    Return 0
End Function

