; jpackage org.allbinary.logic.visual.dhtml.style.color
; jclass ColorsView extends Object implements DomNodeInterface
; jfield ColorsView commonPhoneStrings HEXRADIX MAX delta
Global ColorsView__sinit% = 0
Function ColorsView__clinit%()
    If (ColorsView__sinit <> 0) Then
        Return 0
    EndIf
    ColorsView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ColorsView__initFields%(this%)
    ColorsView__uset_commonPhoneStrings(this, CommonPhoneStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorsView__uset_HEXRADIX(this, 16)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorsView__uset_MAX(this, 255)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorsView__uset_delta(this, 20)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorsView__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorsView__initFields(this)
    Return 0
    Return 0
End Function
Function ColorsView__new_0%()
    Local this%
    ColorsView__clinit()
    this = jnew(jcid_ColorsView, jsize_ColorsView)
    ColorsView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorsView__m_getColorNode_4__pOIII%(this%, p_document%, p_redIndex%, p_greenIndex%, p_blueIndex%)
    Local l_document%, l_redIndex%, l_greenIndex%, l_blueIndex%, l_hexColorStringBuffer%, l_colorNode%
    l_document = p_document
    l_redIndex = p_redIndex
    l_greenIndex = p_greenIndex
    l_blueIndex = p_blueIndex
    l_hexColorStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_redIndex < ColorsView__uget_HEXRADIX(this)) Then
        jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_redIndex, ColorsView__uget_HEXRADIX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_greenIndex < ColorsView__uget_HEXRADIX(this)) Then
        jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_greenIndex, ColorsView__uget_HEXRADIX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_blueIndex < ColorsView__uget_HEXRADIX(this)) Then
        jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_blueIndex, ColorsView__uget_HEXRADIX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(ColorData__s_getInstance_0()), jm_toString_0(l_hexColorStringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_colorNode
    Return 0
    Return 0
End Function
Function ColorsView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_blackNode%, l_index%, jfirst_N68323%, l_hexColorStringBuffer%
    Local l_colorNode%, l_whiteNode%, l_blueIndex%, jfirst_N69097%, l_greenIndex%, jfirst_N69105%
    Local l_redIndex%, jfirst_N69113%, jfirst_N69468%, jfirst_N69476%, jfirst_N69484%, jfirst_N69839%
    Local jfirst_N69847%, jfirst_N69855%, jfirst_N70210%, jfirst_N70218%, jfirst_N70226%
    l_document = p_document
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(ColorsData__s_getInstance_0()), jr_str(jls_93893c8ce411fa24))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_blackNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(ColorData__s_getInstance_0()), jr_str(jls_670b14728ad9902a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_blackNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68323 = 1
    Repeat
        If (Not jfirst_N68323) Then
            l_index = (l_index + ColorsView__uget_delta(this))
        EndIf
        jfirst_N68323 = 0
        If (Not (l_index < ColorsView__uget_MAX(this))) Then
            Exit
        EndIf
        l_hexColorStringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < ColorsView__uget_HEXRADIX(this)) Then
            jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_index, ColorsView__uget_HEXRADIX(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < ColorsView__uget_HEXRADIX(this)) Then
            jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_index, ColorsView__uget_HEXRADIX(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index < ColorsView__uget_HEXRADIX(this)) Then
            jm_append_1__hS(l_hexColorStringBuffer, jgetf_ZERO(ColorsView__uget_commonPhoneStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_append_1__hS(l_hexColorStringBuffer, Integer__s_toString_2__hII(l_index, ColorsView__uget_HEXRADIX(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_colorNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(ColorData__s_getInstance_0()), jm_toString_0(l_hexColorStringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_node, l_colorNode)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_whiteNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(ColorData__s_getInstance_0()), jr_str(jls_f59b7efafd800e27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_whiteNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_blueIndex = jidiv(ColorsView__uget_MAX(this), 2)
    jfirst_N69097 = 1
    Repeat
        If (Not jfirst_N69097) Then
            l_blueIndex = (l_blueIndex + ColorsView__uget_delta(this))
        EndIf
        jfirst_N69097 = 0
        If (Not (l_blueIndex < ColorsView__uget_MAX(this))) Then
            Exit
        EndIf
        l_greenIndex = 0
        jfirst_N69105 = 1
        Repeat
            If (Not jfirst_N69105) Then
                l_greenIndex = (l_greenIndex + ColorsView__uget_delta(this))
            EndIf
            jfirst_N69105 = 0
            If (Not (l_greenIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                Exit
            EndIf
            l_redIndex = 0
            jfirst_N69113 = 1
            Repeat
                If (Not jfirst_N69113) Then
                    l_redIndex = (l_redIndex + ColorsView__uget_delta(this))
                EndIf
                jfirst_N69113 = 0
                If (Not (l_redIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_node, jm_getColorNode_4__hOIII(this, l_document, l_redIndex, l_greenIndex, l_blueIndex))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_redIndex = jidiv(ColorsView__uget_MAX(this), 2)
    jfirst_N69468 = 1
    Repeat
        If (Not jfirst_N69468) Then
            l_redIndex = (l_redIndex + ColorsView__uget_delta(this))
        EndIf
        jfirst_N69468 = 0
        If (Not (l_redIndex < ColorsView__uget_MAX(this))) Then
            Exit
        EndIf
        l_greenIndex = 0
        jfirst_N69476 = 1
        Repeat
            If (Not jfirst_N69476) Then
                l_greenIndex = (l_greenIndex + ColorsView__uget_delta(this))
            EndIf
            jfirst_N69476 = 0
            If (Not (l_greenIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                Exit
            EndIf
            l_blueIndex = 0
            jfirst_N69484 = 1
            Repeat
                If (Not jfirst_N69484) Then
                    l_blueIndex = (l_blueIndex + ColorsView__uget_delta(this))
                EndIf
                jfirst_N69484 = 0
                If (Not (l_blueIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_node, jm_getColorNode_4__hOIII(this, l_document, l_redIndex, l_greenIndex, l_blueIndex))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_greenIndex = jidiv(ColorsView__uget_MAX(this), 2)
    jfirst_N69839 = 1
    Repeat
        If (Not jfirst_N69839) Then
            l_greenIndex = (l_greenIndex + ColorsView__uget_delta(this))
        EndIf
        jfirst_N69839 = 0
        If (Not (l_greenIndex < ColorsView__uget_MAX(this))) Then
            Exit
        EndIf
        l_redIndex = 0
        jfirst_N69847 = 1
        Repeat
            If (Not jfirst_N69847) Then
                l_redIndex = (l_redIndex + ColorsView__uget_delta(this))
            EndIf
            jfirst_N69847 = 0
            If (Not (l_redIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                Exit
            EndIf
            l_blueIndex = 0
            jfirst_N69855 = 1
            Repeat
                If (Not jfirst_N69855) Then
                    l_blueIndex = (l_blueIndex + ColorsView__uget_delta(this))
                EndIf
                jfirst_N69855 = 0
                If (Not (l_blueIndex < jidiv(ColorsView__uget_MAX(this), 2))) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_node, jm_getColorNode_4__hOIII(this, l_document, l_redIndex, l_greenIndex, l_blueIndex))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_greenIndex = 0
    jfirst_N70210 = 1
    Repeat
        If (Not jfirst_N70210) Then
            l_greenIndex = (l_greenIndex + (2 * ColorsView__uget_delta(this)))
        EndIf
        jfirst_N70210 = 0
        If (Not (l_greenIndex < ColorsView__uget_MAX(this))) Then
            Exit
        EndIf
        l_redIndex = 0
        jfirst_N70218 = 1
        Repeat
            If (Not jfirst_N70218) Then
                l_redIndex = (l_redIndex + (2 * ColorsView__uget_delta(this)))
            EndIf
            jfirst_N70218 = 0
            If (Not (l_redIndex < ColorsView__uget_MAX(this))) Then
                Exit
            EndIf
            l_blueIndex = 0
            jfirst_N70226 = 1
            Repeat
                If (Not jfirst_N70226) Then
                    l_blueIndex = (l_blueIndex + (2 * ColorsView__uget_delta(this)))
                EndIf
                jfirst_N70226 = 0
                If (Not (l_blueIndex < ColorsView__uget_MAX(this))) Then
                    Exit
                EndIf
                jm_appendChild_1__hO(l_node, jm_getColorNode_4__hOIII(this, l_document, l_redIndex, l_greenIndex, l_blueIndex))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_670b14728ad9902a "000000"
; jstr jls_93893c8ce411fa24 "RGB Colors In Hex"
; jstr jls_f59b7efafd800e27 "FFFFFF"

