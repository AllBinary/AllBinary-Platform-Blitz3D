; jpackage org.allbinary.graphics.form.item.validation
; jclass TextItemUserIdentifierVisitor extends Visitor
; jfield TextItemUserIdentifierVisitor logUtil
Global TextItemUserIdentifierVisitor__sinit% = 0
Function TextItemUserIdentifierVisitor__clinit%()
    If (TextItemUserIdentifierVisitor__sinit <> 0) Then
        Return 0
    EndIf
    TextItemUserIdentifierVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function TextItemUserIdentifierVisitor__initFields%(this%)
    TextItemUserIdentifierVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextItemUserIdentifierVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextItemUserIdentifierVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function TextItemUserIdentifierVisitor__new_0%()
    Local this%
    TextItemUserIdentifierVisitor__clinit()
    this = jnew(jcid_TextItemUserIdentifierVisitor, jsize_TextItemUserIdentifierVisitor)
    TextItemUserIdentifierVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextItemUserIdentifierVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_value%, l_charValue%, l_stringValidationUtil%, jt_0%, l_e%, l_commonStrings%
    l_anyType = p_anyType
    l_value = l_anyType
    If (jm_length_0(l_value) < 2) Then
        l_charValue = jm_charAt_1__hI(l_value, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isNumber_1__hS(l_stringValidationUtil, l_value) <> 0) Then
            Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
        ElseIf (jm_isLetter_1__hC(this, l_charValue) <> 0) Then
            Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
        Else
            Repeat
                jm_fireError_1__hS(TextNotificationUtil__s_getInstance_0(), jr_str(jls_93f5d3ead1d3864b))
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
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(TextItemUserIdentifierVisitor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_VISIT(l_commonStrings), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return jgetf_FALSE(BooleanFactory__s_getInstance_0())
        EndIf
    Else
        Return jgetf_FALSE(BooleanFactory__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function TextItemUserIdentifierVisitor__m_isLetter_1__pC%(this%, p_charValue%)
    Local l_charValue%, l_value%
    l_charValue = p_charValue
    l_value = l_charValue
    Return ((((l_value > 64) And (l_value < 91))) Or (((l_value > 96) And (l_value < 123))))
    Return 0
    Return 0
End Function
; jstr jls_93f5d3ead1d3864b "Only Letters & Numbers Allowed"

