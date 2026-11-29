; jpackage org.allbinary.input.automation.module.game
; jclass MagicGameObject extends MeteredGameObject implements MagicGameObjectInterface
; jfield MagicGameObject MP_LABEL
Global MagicGameObject__sinit% = 0
Function MagicGameObject__clinit%()
    If (MagicGameObject__sinit <> 0) Then
        Return 0
    EndIf
    MagicGameObject__sinit = 1
    MeteredGameObject__clinit()
    Return 0
    Return 0
End Function
Function MagicGameObject__initFields%(this%)
    MagicGameObject__uset_MP_LABEL(this, jr_str(jls_33bac555acb71c44))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MagicGameObject__init_4%(this%, p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local l_bufferedImage%, l_minX%, l_maxX%, l_y%
    l_bufferedImage = p_bufferedImage
    l_minX = p_minX
    l_maxX = p_maxX
    l_y = p_y
    MeteredGameObject__init_4(this, l_bufferedImage, l_minX, l_maxX, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MagicGameObject__initFields(this)
    Return 0
    Return 0
End Function
Function MagicGameObject__new_4%(p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local this%
    MagicGameObject__clinit()
    this = jnew(jcid_MagicGameObject, jsize_MagicGameObject)
    MagicGameObject__init_4(this, p_bufferedImage, p_minX, p_maxX, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MagicGameObject__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MagicGameObject__uget_MP_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MeteredGameObject__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_33bac555acb71c44 "MP:"

