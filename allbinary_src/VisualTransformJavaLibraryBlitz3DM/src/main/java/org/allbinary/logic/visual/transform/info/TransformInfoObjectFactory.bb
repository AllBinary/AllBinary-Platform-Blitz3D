; jpackage org.allbinary.logic.visual.transform.info
; jclass TransformInfoObjectFactory extends Object
; jfield TransformInfoObjectFactory logUtil
Global TransformInfoObjectFactory__sinit% = 0
Global TransformInfoObjectFactory__sv_instance% = 0
Function TransformInfoObjectFactory__sget_instance%()
    TransformInfoObjectFactory__clinit()
    Return TransformInfoObjectFactory__sv_instance
    Return 0
End Function
Function TransformInfoObjectFactory__sset_instance%(v%)
    TransformInfoObjectFactory__clinit()
    TransformInfoObjectFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransformInfoObjectFactory__clinit%()
    If (TransformInfoObjectFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectFactory__sinit = 1
    Object__clinit()
    TransformInfoObjectFactory__sv_instance = TransformInfoObjectFactory__new_0()
    Return 0
    Return 0
End Function
Function TransformInfoObjectFactory__initFields%(this%)
    TransformInfoObjectFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoObjectFactory__s_getInstance_0%()
    TransformInfoObjectFactory__clinit()
    Return TransformInfoObjectFactory__sget_instance()
    Return 0
    Return 0
End Function
Function TransformInfoObjectFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoObjectFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TransformInfoObjectFactory__new_0%()
    Local this%
    TransformInfoObjectFactory__clinit()
    this = jnew(jcid_TransformInfoObjectFactory, jsize_TransformInfoObjectFactory)
    TransformInfoObjectFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoObjectFactory__m_getInstance_2__pOO%(this%, p_abeClientInformation%, p_transformInfoInterface%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_commonStrings%, l_params%, l_classes%
    Local l_anyType%, l_stringBuffer%, jt_0%, l_e%, l_error%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORY(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(TransformInfoObjectFactory__uget_logUtil(this), jr_concat(jr_str(jls_161d681420b1476a), jm_getName_0(l_transformInfoInterface)), this, jgetf_GET_INSTANCE(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_params = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_classes = jr_newArray(1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_classes, 0, jr_str(jls_568bc629349184b5))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_params, 0, l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_getInstance_4__hOSAA(AbeFactory__s_getInstance_0(), l_abeClientInformation, jm_getObjectFile_0(l_transformInfoInterface), l_classes, l_params)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_anyType = 0) Then
            If (l_transformInfoInterface <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_7c2b26491adf4cb3))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(l_transformInfoInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_8fb77cda0351acea))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getObjectFile_0(l_transformInfoInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_str(jls_e4ab6ca8f13c4c61)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return l_anyType
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_c515dbf005e41a57)
        If (l_transformInfoInterface <> 0) Then
            l_error = jr_concat(l_error, jm_getName_0(l_transformInfoInterface))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(TransformInfoObjectFactory__uget_logUtil(this), l_error, this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            l_error = jr_str(jls_c515dbf005e41a57)
            If (l_transformInfoInterface <> 0) Then
                l_error = jr_concat(l_error, jm_getName_0(l_transformInfoInterface))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_commonStrings = CommonStrings__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_put_4__hSOSU(TransformInfoObjectFactory__uget_logUtil(this), l_error, this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jthrow(l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_161d681420b1476a "Creating View: "
; jstr jls_568bc629349184b5 "TransformInfoInterface"
; jstr jls_7c2b26491adf4cb3 "~000ANo Such View Name: "
; jstr jls_8fb77cda0351acea "~000ANo Such View Object: "
; jstr jls_c515dbf005e41a57 "Failed To Get Instance: "
; jstr jls_e4ab6ca8f13c4c61 "No Such View Object since transformInfo is null"

