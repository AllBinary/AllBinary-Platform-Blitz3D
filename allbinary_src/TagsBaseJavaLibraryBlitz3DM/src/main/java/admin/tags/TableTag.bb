; jpackage admin.tags
; jclass TableTag extends PropertiesTag
; jfield TableTag logUtil enabled tagHelperFactoryInterface tagRequestHelperFactoryInterface requestObject current total
Global TableTag__sinit% = 0
Function TableTag__clinit%()
    If (TableTag__sinit <> 0) Then
        Return 0
    EndIf
    TableTag__sinit = 1
    PropertiesTag__clinit()
    Return 0
    Return 0
End Function
Function TableTag__initFields%(this%)
    TableTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TableTag__init_0%(this%)
    PropertiesTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TableTag__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TableTag__uget_logUtil(this), jgetf_START(TableTag__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TableTag__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TableTag__new_0%()
    Local this%
    TableTag__clinit()
    this = jnew(jcid_TableTag, jsize_TableTag)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TableTag__m_setIsSelected_1__pS%(this%, p_enabled%)
    Local l_enabled%
    l_enabled = p_enabled
    TableTag__uset_enabled(this, l_enabled)
    Return 0
    Return 0
End Function
Function TableTag__m_isEnabled_0%(this%)
    Local jt_0%
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), TableTag__uget_enabled(this)) = 0) Then
        jt_0 = (jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), TableTag__uget_enabled(this)) <> 0)
        If Not jt_0 Then
            jt_0 = (jm_compareTo_1__hS(TableTag__uget_enabled(this), jr_str(jls_ed2b5c0139cec8ad)) = 0)
        EndIf
        If jt_0 Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TableTag__m_setTagHelperFactory_1__pO%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    TableTag__uset_tagHelperFactoryInterface(this, l_tagHelperFactoryInterface)
    Return 0
    Return 0
End Function
Function TableTag__m_getTagHelperFactoryInterface_0%(this%)
    Return TableTag__uget_tagHelperFactoryInterface(this)
    Return 0
    Return 0
End Function
Function TableTag__m_setTagRequestHelperFactory_1__pO%(this%, p_tagHelperFactoryInterface%)
    Local l_tagHelperFactoryInterface%
    l_tagHelperFactoryInterface = p_tagHelperFactoryInterface
    TableTag__uset_tagRequestHelperFactoryInterface(this, l_tagHelperFactoryInterface)
    Return 0
    Return 0
End Function
Function TableTag__m_getTagRequestHelperFactoryInterface_0%(this%)
    Return TableTag__uget_tagRequestHelperFactoryInterface(this)
    Return 0
    Return 0
End Function
Function TableTag__m_setCurrent_1__pO%(this%, p_current%)
    Local l_current%
    l_current = p_current
    TableTag__uset_current(this, l_current)
    Return 0
    Return 0
End Function
Function TableTag__m_getCurrent_0%(this%)
    Return TableTag__uget_current(this)
    Return 0
    Return 0
End Function
Function TableTag__m_setTotal_1__pO%(this%, p_total%)
    Local l_total%
    l_total = p_total
    TableTag__uset_total(this, l_total)
    Return 0
    Return 0
End Function
Function TableTag__m_getTotal_0%(this%)
    Return TableTag__uget_total(this)
    Return 0
    Return 0
End Function
Function TableTag__m_drop_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), TableTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_6e9d25362c485bc3), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_7eff91071ae89270)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jgetf_DROP(TableTag__uget_commonStrings(this)), l_e)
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
Function TableTag__m_create_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), TableTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_76ea0bebb3c22822), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_67179e34e360dd53)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_21140cdbfc5adac0), l_e)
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
Function TableTag__m_restore_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), TableTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_bb2ac0b8da1f64a3), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_cebbb7bd2c2a91d0)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_e5c460137a981b96), l_e)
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
Function TableTag__m_backup_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hUU(jm_getTagHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), TableTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_402051f4be0cc3aa), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_ab33fe29ae5af91d)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_a1996b8bdb39c650), l_e)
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
Function TableTag__m_insert_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(TableTag__uget_requestObject(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_e0df5f3dfd2650ae), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, TableTag__uget_requestObject(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_d741b0eb1bd65dfe)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_ea737e664d79da12), l_e)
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
Function TableTag__m_delete_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(TableTag__uget_requestObject(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jgetf_delete(TableTag__uget_commonStrings(this)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, TableTag__uget_requestObject(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_e274abcaad0a7fff)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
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
Function TableTag__m_update_0%(this%)
    Local l_helperClass%, l_method%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_helperClass = jr_classNameOf(TableTag__uget_requestObject(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_3ac340832f29c115), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, TableTag__uget_requestObject(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_0b14fc13980d925a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(TableTag__uget_logUtil(this), jgetf_EXCEPTION(TableTag__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
Function TableTag__m_doStartTag_0%(this%)
    Local l_request%, l_stringBuffer%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, l_output%, jt_6%
    Local l_e%, jt_7%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_request = jm_getRequest_0(TableTag__uget_pageContext(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0fb8853e53fb7e90))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(jm_getTagHelperFactoryInterface_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_faa7a8be9fa9f0c0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getRequestURI_0(l_request))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(TableTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(TableTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_getTagRequestHelperFactoryInterface_0(this) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(TableTag__uget_logUtil(this), jr_concat(jr_str(jls_fe95f5a26a1298ba), jr_classNameOf(jm_getTagRequestHelperFactoryInterface_0(this))), this, jgetf_DO_START_TAG(TableTag__uget_tagStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(TableTag__uget_logUtil(this), jr_str(jls_7168148a4832de8e), this, jgetf_DO_START_TAG(TableTag__uget_tagStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TableTag__uget_logUtil(this), jr_concat(jr_str(jls_5527aefb057e515b), jr_strOf(jm_getCommand_0(this))), this, jgetf_DO_START_TAG(TableTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isEnabled_0(this) <> 0) Then
            If (jm_getCommand_0(this) <> 0) Then
                jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(TableTag__uget_commonStrings(this))) = 0)
                If Not jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT_INTO(SqlStrings__s_getInstance_0())) = 0)
                EndIf
                jt_1 = jt_0
                If Not jt_1 Then
                    jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(TableTag__uget_commonStrings(this))) = 0)
                EndIf
                jt_2 = jt_1
                If Not jt_2 Then
                    jt_2 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(TableTag__uget_commonStrings(this))) = 0)
                EndIf
                jt_3 = jt_2
                If Not jt_3 Then
                    jt_3 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(SqlStrings__s_getInstance_0())) = 0)
                EndIf
                If jt_3 Then
                    TableTag__uset_requestObject(this, jm_getInstance_2__hUU(jm_getTagRequestHelperFactoryInterface_0(this), jm_getPropertiesHashMap_0(this), TableTag__uget_pageContext(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jt_4 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(TableTag__uget_commonStrings(this))) = 0)
                If Not jt_4 Then
                    jt_4 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT_INTO(SqlStrings__s_getInstance_0())) = 0)
                EndIf
                If jt_4 Then
                    jm_insert_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(TableTag__uget_commonStrings(this))) = 0) Then
                    jm_delete_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jt_5 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(TableTag__uget_commonStrings(this))) = 0)
                    If Not jt_5 Then
                        jt_5 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(SqlStrings__s_getInstance_0())) = 0)
                    EndIf
                    If jt_5 Then
                        jm_update_0(this)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
                If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_BACKUP()) = 0) Then
                    l_output = jm_backup_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return TableTag__uget_SKIP_BODY(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_RESTORE()) = 0) Then
                    jm_put_2__hSO(jm_getPropertiesHashMap_0(this), jr_str(jls_43b5c9175984c071), jm_getCurrent_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_put_2__hSO(jm_getPropertiesHashMap_0(this), jr_str(jls_fbb44b4487415b13), jm_getTotal_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_output = jm_restore_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return TableTag__uget_SKIP_BODY(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(TableTag__uget_commonStrings(this))) = 0) Then
                    l_output = jm_drop_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return TableTag__uget_SKIP_BODY(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(TableTag__uget_commonStrings(this))) = 0) Then
                    l_output = jm_create_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    Return TableTag__uget_SKIP_BODY(this)
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(TableTag__uget_commonStrings(this))) = 0) Then
                    l_output = jm_insert_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(TableTag__uget_commonStrings(this))) = 0) Then
                    l_output = jm_delete_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(TableTag__uget_commonStrings(this))) = 0) Then
                    l_output = jm_update_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGEXTRAOUTPUT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_print_1__hS(jm_getOut_0(TableTag__uget_pageContext(this)), jr_concat(l_output, jr_str(jls_9039450fb67fb805)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
            EndIf
        EndIf
        Return TableTag__uget_EVAL_BODY_INCLUDE(this)
        Exit
    Forever
    jt_6 = (jexc <> 0)
    If jt_6 Then
        jt_6 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_6 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(TableTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return TableTag__uget_SKIP_BODY(this)
    Else
        jt_7 = (jexc <> 0)
        If jt_7 Then
            jt_7 = (jr_catch(jcid_Exception))
        EndIf
        If jt_7 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(TableTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return TableTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0b14fc13980d925a "Failed to update"
; jstr jls_0fb8853e53fb7e90 "TableTag Helper: "
; jstr jls_21140cdbfc5adac0 "create()"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_402051f4be0cc3aa "backup"
; jstr jls_43b5c9175984c071 "current"
; jstr jls_5527aefb057e515b "TableTag this.getCommand(): "
; jstr jls_67179e34e360dd53 "Failed to create table"
; jstr jls_6e9d25362c485bc3 "drop"
; jstr jls_7168148a4832de8e "TableTag RequestHelper: null"
; jstr jls_76ea0bebb3c22822 "create"
; jstr jls_7eff91071ae89270 "Failed to drop table"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_a1996b8bdb39c650 "backup()"
; jstr jls_ab33fe29ae5af91d "Failed to make backup"
; jstr jls_bb2ac0b8da1f64a3 "restore"
; jstr jls_cebbb7bd2c2a91d0 "Failed to restore backup"
; jstr jls_d741b0eb1bd65dfe "Failed to insert"
; jstr jls_e0df5f3dfd2650ae "insert"
; jstr jls_e274abcaad0a7fff "Failed to delete"
; jstr jls_e5c460137a981b96 "restore()"
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_ed2b5c0139cec8ad "on"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_faa7a8be9fa9f0c0 " Request URI: "
; jstr jls_fbb44b4487415b13 "total"
; jstr jls_fe95f5a26a1298ba "TableTag RequestHelper: "

