; jpackage taghelpers.transform.info
; jclass TransformInfoRequestHelper extends ModifyTable
; jfield TransformInfoRequestHelper logUtil transformInfoInterface
Global TransformInfoRequestHelper__sinit% = 0
Function TransformInfoRequestHelper__clinit%()
    If (TransformInfoRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    TransformInfoRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelper__initFields%(this%)
    TransformInfoRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformInfoRequestHelper__initFields(this)
    TransformInfoRequestHelper__uset_transformInfoInterface(this, TransformInfoHttpStoreNoManipulation__new_2(l_propertiesHashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    TransformInfoRequestHelper__clinit()
    this = jnew(jcid_TransformInfoRequestHelper, jsize_TransformInfoRequestHelper)
    TransformInfoRequestHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformInfoRequestHelper__m_update_0%(this%)
    Local l_success%, l_hashMapData%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_d1ae6863be68f1b6)
        l_hashMapData = jm_toHashMap_0(TransformInfoRequestHelper__uget_transformInfoInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_1__hO(TransformInfoEntityBuilder__s_getInstance_0(), l_hashMapData)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_4f59d75496a974d3)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(TransformInfoRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelper__m_insert_0%(this%)
    Local l_success%, l_values%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_c6168b8ffcc8ec22)
        l_values = jm_toVector_0(TransformInfoRequestHelper__uget_transformInfoInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(TransformInfoEntityBuilder__s_getInstance_0(), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_ea737e664d79da12))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_c22d90e66788f760)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(TransformInfoRequestHelper__uget_commonStrings(this)), this, jr_str(jls_ea737e664d79da12), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformInfoRequestHelper__m_delete_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_868903fa7bc939d9)
        jm_delete_1__hO(TransformInfoEntityBuilder__s_getInstance_0(), jm_getKey_0(TransformInfoRequestHelper__uget_transformInfoInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransformInfoRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_2f21dc8881889d7c)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TransformInfoRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(TransformInfoRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2f21dc8881889d7c "Failed to delete storefronts table"
; jstr jls_4f59d75496a974d3 "Failed to update storefronts table"
; jstr jls_868903fa7bc939d9 "Delete Successfully"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_c22d90e66788f760 "Failed to add storefronts table"
; jstr jls_c6168b8ffcc8ec22 "Added TransformInfo Successfully"
; jstr jls_d1ae6863be68f1b6 "Updated Successfully"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_f469e410ff8a1f94 "update()"

