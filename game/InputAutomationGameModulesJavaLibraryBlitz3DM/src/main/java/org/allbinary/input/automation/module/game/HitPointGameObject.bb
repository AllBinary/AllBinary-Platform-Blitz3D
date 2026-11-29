; jpackage org.allbinary.input.automation.module.game
; jclass HitPointGameObject extends MeteredGameObject implements HitPointGameObjectInterface
; jfield HitPointGameObject damaged closeDeath HP_LABEL IS_DAMAGED_LABEL IS_CLOSE_DEATH_LABEL
Global HitPointGameObject__sinit% = 0
Function HitPointGameObject__clinit%()
    If (HitPointGameObject__sinit <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__sinit = 1
    MeteredGameObject__clinit()
    Return 0
    Return 0
End Function
Function HitPointGameObject__initFields%(this%)
    HitPointGameObject__uset_damaged(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__uset_closeDeath(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__uset_HP_LABEL(this, jr_str(jls_c4b84a651c0a8aa9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__uset_IS_DAMAGED_LABEL(this, jr_str(jls_f8c37fa82c89eb99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__uset_IS_CLOSE_DEATH_LABEL(this, jr_str(jls_392f562b38f643c2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HitPointGameObject__init_4%(this%, p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local l_bufferedImage%, l_minX%, l_maxX%, l_y%
    l_bufferedImage = p_bufferedImage
    l_minX = p_minX
    l_maxX = p_maxX
    l_y = p_y
    MeteredGameObject__init_4(this, l_bufferedImage, l_minX, l_maxX, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HitPointGameObject__initFields(this)
    If (jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), (jr_alen(l_bufferedImage) - 1)))) < jf(1065353216)) Then
        jm_setDamaged_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setDamaged_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), (jr_alen(l_bufferedImage) - 1)))) > jf(1048576000)) Then
        HitPointGameObject__uset_closeDeath(this, 0)
    Else
        HitPointGameObject__uset_closeDeath(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function HitPointGameObject__new_4%(p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local this%
    HitPointGameObject__clinit()
    this = jnew(jcid_HitPointGameObject, jsize_HitPointGameObject)
    HitPointGameObject__init_4(this, p_bufferedImage, p_minX, p_maxX, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HitPointGameObject__m_isMoreThan_1__pD%(this%, p_aFloat%)
    Local l_aFloat%
    l_aFloat = p_aFloat
    If (jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), (jr_alen(jm_getRatios_0(this)) - 1)))) > jf(l_aFloat)) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HitPointGameObject__m_isCloseDeath_0%(this%)
    Return HitPointGameObject__uget_closeDeath(this)
    Return 0
    Return 0
End Function
Function HitPointGameObject__m_setCloseDeath_1__pZ%(this%, p_closeDeath%)
    Local l_closeDeath%
    l_closeDeath = p_closeDeath
    HitPointGameObject__uset_closeDeath(this, l_closeDeath)
    Return 0
    Return 0
End Function
Function HitPointGameObject__m_isDamaged_0%(this%)
    Return HitPointGameObject__uget_damaged(this)
    Return 0
    Return 0
End Function
Function HitPointGameObject__m_setDamaged_1__pZ%(this%, p_damaged%)
    Local l_damaged%
    l_damaged = p_damaged
    HitPointGameObject__uset_damaged(this, l_damaged)
    Return 0
    Return 0
End Function
Function HitPointGameObject__m_toString_0%(this%)
    Local l_commonSeps%, l_stringBuffer%
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HitPointGameObject__uget_HP_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MeteredGameObject__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HitPointGameObject__uget_IS_DAMAGED_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isDamaged_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HitPointGameObject__uget_IS_CLOSE_DEATH_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isCloseDeath_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_392f562b38f643c2 "isCloseDeath: "
; jstr jls_c4b84a651c0a8aa9 "HP: "
; jstr jls_f8c37fa82c89eb99 "isDamaged: "

