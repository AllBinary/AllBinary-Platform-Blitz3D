; jpackage org.allbinary.graphics.form.item.validation
; jclass TextItemNumberVisitor extends Visitor
; jfield TextItemNumberVisitor logUtil
Global TextItemNumberVisitor__sinit% = 0
Function TextItemNumberVisitor__clinit%()
    If (TextItemNumberVisitor__sinit <> 0) Then
        Return 0
    EndIf
    TextItemNumberVisitor__sinit = 1
    Visitor__clinit()
    Return 0
    Return 0
End Function
Function TextItemNumberVisitor__initFields%(this%)
    TextItemNumberVisitor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TextItemNumberVisitor__init_0%(this%)
    Visitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TextItemNumberVisitor__initFields(this)
    Return 0
    Return 0
End Function
Function TextItemNumberVisitor__new_0%()
    Local this%
    TextItemNumberVisitor__clinit()
    this = jnew(jcid_TextItemNumberVisitor, jsize_TextItemNumberVisitor)
    TextItemNumberVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextItemNumberVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_value%, l_stringValidationUtil%, jt_0%, l_e%, l_commonStrings%
    l_anyType = p_anyType
    l_value = l_anyType
    If (jm_length_0(l_value) < 2) Then
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isNumber_1__hS(l_stringValidationUtil, l_value) <> 0) Then
            Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
        Else
            Repeat
                jm_fireError_1__hS(TextNotificationUtil__s_getInstance_0(), jr_str(jls_7895effa95f56d56))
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
                jm_put_4__hSOSU(TextItemNumberVisitor__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_VISIT(l_commonStrings), l_e)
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
; jstr jls_7895effa95f56d56 "Numbers Only"

