; jpackage org.allbinary.input.automation.module.game
; jclass MeteredGameObject extends Object implements MeteredGameObjectInterface
; jfield MeteredGameObject ratios good dropping minX maxX y size RATIOS_LABEL IS_GOOD_LABEL IS_DROPPPING_LABEL
Global MeteredGameObject__sinit% = 0
Function MeteredGameObject__clinit%()
    If (MeteredGameObject__sinit <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MeteredGameObject__initFields%(this%)
    MeteredGameObject__uset_good(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__uset_dropping(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__uset_RATIOS_LABEL(this, jr_str(jls_e25ef18b416743da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__uset_IS_GOOD_LABEL(this, jr_str(jls_0b4dee88ba967d4c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__uset_IS_DROPPPING_LABEL(this, jr_str(jls_800e01714548cde1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MeteredGameObject__init_4%(this%, p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local l_bufferedImage%, l_minX%, l_maxX%, l_y%, l_index%, jfirst_N67251%, l_nominator%
    l_bufferedImage = p_bufferedImage
    l_minX = p_minX
    l_maxX = p_maxX
    l_y = p_y
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MeteredGameObject__initFields(this)
    jm_setRatios_1__hA(this, jr_newArray(jr_alen(l_bufferedImage)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinX_1__hO(this, l_minX)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxX_1__hO(this, l_maxX)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setY_1__hO(this, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hU(this, (l_maxX - l_minX))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67251 = 1
    Repeat
        If (Not jfirst_N67251) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67251 = 0
        If (Not (l_index < jr_alen(l_bufferedImage))) Then
            Exit
        EndIf
        l_nominator = GraphicsAnalysisUtil__s_getNominator_4__hOOOO(jr_aget(l_bufferedImage, l_index), jm_getMinX_0(this), jm_getMaxX_0(this), jm_getY_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jm_getRatios_0(this), l_index, Double__new_1(jd((jf(l_nominator) / jf(jm_getSize_0(this))))))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), (jr_alen(l_bufferedImage) - 1)))) > jf(1064178811)) Then
        jm_setGood_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setGood_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), (jr_alen(l_bufferedImage) - 1)))) < jf(jm_doubleValue_0(jr_aget(jm_getRatios_0(this), 0)))) Then
        jm_setDropping_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setDropping_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MeteredGameObject__new_4%(p_bufferedImage%, p_minX%, p_maxX%, p_y%)
    Local this%
    MeteredGameObject__clinit()
    this = jnew(jcid_MeteredGameObject, jsize_MeteredGameObject)
    MeteredGameObject__init_4(this, p_bufferedImage, p_minX, p_maxX, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MeteredGameObject__m_isGood_0%(this%)
    Return MeteredGameObject__uget_good(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setGood_1__pZ%(this%, p_good%)
    Local l_good%
    l_good = p_good
    MeteredGameObject__uset_good(this, l_good)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_isDropping_0%(this%)
    Return MeteredGameObject__uget_dropping(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setDropping_1__pZ%(this%, p_dropping%)
    Local l_dropping%
    l_dropping = p_dropping
    MeteredGameObject__uset_dropping(this, l_dropping)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_getRatios_0%(this%)
    Return MeteredGameObject__uget_ratios(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_toString_0%(this%)
    Local l_stringBuffer%, l_commonSeps%, l_index%, jfirst_N68308%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MeteredGameObject__uget_RATIOS_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68308 = 1
    Repeat
        If (Not jfirst_N68308) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68308 = 0
        If (Not (l_index < jr_alen(jm_getRatios_0(this)))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(jr_aget(jm_getRatios_0(this), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < (jr_alen(jm_getRatios_0(this)) - 1)) Then
            jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MeteredGameObject__uget_IS_GOOD_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isGood_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, MeteredGameObject__uget_IS_DROPPPING_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isDropping_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setRatios_1__pA%(this%, p_ratios%)
    Local l_ratios%
    l_ratios = p_ratios
    MeteredGameObject__uset_ratios(this, l_ratios)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_getMinX_0%(this%)
    Return MeteredGameObject__uget_minX(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setMinX_1__pO%(this%, p_minX%)
    Local l_minX%
    l_minX = p_minX
    MeteredGameObject__uset_minX(this, l_minX)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_getMaxX_0%(this%)
    Return MeteredGameObject__uget_maxX(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setMaxX_1__pO%(this%, p_maxX%)
    Local l_maxX%
    l_maxX = p_maxX
    MeteredGameObject__uset_maxX(this, l_maxX)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_getY_0%(this%)
    Return MeteredGameObject__uget_y(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setY_1__pO%(this%, p_y%)
    Local l_y%
    l_y = p_y
    MeteredGameObject__uset_y(this, l_y)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_getSize_0%(this%)
    Return MeteredGameObject__uget_size(this)
    Return 0
    Return 0
End Function
Function MeteredGameObject__m_setSize_1__pO%(this%, p_size%)
    Local l_size%
    l_size = p_size
    MeteredGameObject__uset_size(this, l_size)
    Return 0
    Return 0
End Function
; jstr jls_0b4dee88ba967d4c "isGood: "
; jstr jls_800e01714548cde1 "isDropping: "
; jstr jls_e25ef18b416743da "Ratios: "

