; jpackage org.allbinary.game.layer
; jclass LayerUtil extends Object
Global LayerUtil__sinit% = 0
Global LayerUtil__sv_HASHTABLE% = 0
Function LayerUtil__sget_HASHTABLE%()
    LayerUtil__clinit()
    Return LayerUtil__sv_HASHTABLE
    Return 0
End Function
Function LayerUtil__sset_HASHTABLE%(v%)
    LayerUtil__clinit()
    LayerUtil__sv_HASHTABLE = v
    Return v
    Return 0
End Function
Function LayerUtil__clinit%()
    If (LayerUtil__sinit <> 0) Then
        Return 0
    EndIf
    LayerUtil__sinit = 1
    Object__clinit()
    LayerUtil__sv_HASHTABLE = jr_str(jls_80a2679b360f7c2b)
    Return 0
    Return 0
End Function
Function LayerUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerUtil__initFields(this)
    Return 0
End Function
Function LayerUtil__new_0%()
    Local this%
    LayerUtil__clinit()
    this = jnew(jcid_LayerUtil, jsize_LayerUtil)
    LayerUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerUtil__s_toString_4__pOIII%(p_hashtable%, p_x%, p_y%, p_z%)
    Local l_hashtable%, l_x%, l_y%, l_z%, l_commonSeps%, l_positionStrings%, l_stringBuffer%
    LayerUtil__clinit()
    l_hashtable = p_hashtable
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_positionStrings = PositionStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, LayerUtil__sget_HASHTABLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_x)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Z_LABEL(l_positionStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_80a2679b360f7c2b "Hashtable: "

