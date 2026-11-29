; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass BasicItemValidation extends Validation
; jfield BasicItemValidation logUtil MAXWEIGHT MAXPRICE itemInterface
Global BasicItemValidation__sinit% = 0
Function BasicItemValidation__clinit%()
    If (BasicItemValidation__sinit <> 0) Then
        Return 0
    EndIf
    BasicItemValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function BasicItemValidation__initFields%(this%)
    BasicItemValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemValidation__uset_MAXWEIGHT(this, 14)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemValidation__uset_MAXPRICE(this, 14)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicItemValidation__init_1%(this%, p_itemInterface%)
    Local l_itemInterface%
    l_itemInterface = p_itemInterface
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemValidation__initFields(this)
    BasicItemValidation__uset_itemInterface(this, l_itemInterface)
    Return 0
    Return 0
End Function
Function BasicItemValidation__new_1%(p_itemInterface%)
    Local this%
    BasicItemValidation__clinit()
    this = jnew(jcid_BasicItemValidation, jsize_BasicItemValidation)
    BasicItemValidation__init_1(this, p_itemInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicItemValidation__m_isValid_0%(this%)
    Local jt_0%, jt_1%, l_stringValidationUtil%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%
    Local jt_9%, jt_10%, jt_11%, jt_12%, jt_13%, jt_14%, jt_15%, jt_16%, jt_17%, jt_18%, jt_19%
    Local jt_20%, jt_21%, jt_22%, jt_23%, jt_24%, jt_25%, jt_26%, jt_27%, jt_28%, jt_29%, jt_30%
    Local jt_31%, jt_32%, jt_33%, jt_34%, jt_35%, jt_36%, jt_37%, jt_38%, jt_39%, l_e%
    Repeat
        jt_0 = (jm_getId_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(jm_getId_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(jm_getId_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_1 Then
            Return 0
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_2 = (jm_getId_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_2 Then
            jt_2 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getId_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_2 Then
            Return 0
        EndIf
        jt_3 = (jm_getNumber_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_3 Then
            jt_3 = (jm_length_0(jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_4 = jt_3
        If Not jt_4 Then
            jt_4 = (jm_length_0(jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_4 Then
            Return 0
        EndIf
        jt_5 = (jm_getNumber_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_5 Then
            jt_5 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_5 Then
            Return 0
        EndIf
        jt_6 = (jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_6 Then
            jt_6 = (jm_length_0(jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_7 = jt_6
        If Not jt_7 Then
            jt_7 = (jm_length_0(jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_7 Then
            Return 0
        EndIf
        jt_8 = (jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_8 Then
            jt_8 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_8 Then
            Return 0
        EndIf
        jt_9 = (jm_getWeight_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_9 Then
            jt_9 = (jm_length_0(jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_10 = jt_9
        If Not jt_10 Then
            jt_10 = (jm_length_0(jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) > BasicItemValidation__uget_MAXWEIGHT(this))
        EndIf
        If jt_10 Then
            Return 0
        EndIf
        jt_11 = (jm_getWeight_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_11 Then
            jt_11 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_11 Then
            Return 0
        EndIf
        jt_12 = (jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_12 Then
            jt_12 = (jm_length_0(jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_13 = jt_12
        If Not jt_13 Then
            jt_13 = (jm_length_0(jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_13 Then
            Return 0
        EndIf
        jt_14 = (jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_14 Then
            jt_14 = (jm_length_0(jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_15 = jt_14
        If Not jt_15 Then
            jt_15 = (jm_length_0(jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_15 Then
            Return 0
        EndIf
        jt_16 = (jm_getSummary_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_16 Then
            jt_16 = (jm_length_0(jm_getSummary_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_17 = jt_16
        If Not jt_17 Then
            jt_17 = (jm_length_0(jm_getSummary_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_17 Then
            Return 0
        EndIf
        jt_18 = (jm_getDescription_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_18 Then
            jt_18 = (jm_length_0(jm_getDescription_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_19 = jt_18
        If Not jt_19 Then
            jt_19 = (jm_length_0(jm_getDescription_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_19 Then
            Return 0
        EndIf
        jt_20 = (jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_20 Then
            jt_20 = (jm_length_0(jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_21 = jt_20
        If Not jt_21 Then
            jt_21 = (jm_length_0(jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_21 Then
            Return 0
        EndIf
        jt_22 = (jm_getCategory_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_22 Then
            jt_22 = (jm_length_0(jm_getCategory_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_23 = jt_22
        If Not jt_23 Then
            jt_23 = (jm_length_0(jm_getCategory_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_23 Then
            Return 0
        EndIf
        jt_24 = (jm_getType_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_24 Then
            jt_24 = (jm_length_0(jm_getType_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_25 = jt_24
        If Not jt_25 Then
            jt_25 = (jm_length_0(jm_getType_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_25 Then
            Return 0
        EndIf
        jt_26 = (jm_getPrice_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_26 Then
            jt_26 = (jm_isValid_0(jm_getPrice_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_26 Then
            Return 0
        EndIf
        jt_27 = (jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_27 Then
            jt_27 = (jm_length_0(jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_28 = jt_27
        If Not jt_28 Then
            jt_28 = (jm_length_0(jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_28 Then
            Return 0
        EndIf
        jt_29 = (jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_29 Then
            jt_29 = (jm_length_0(jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_30 = jt_29
        If Not jt_30 Then
            jt_30 = (jm_length_0(jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_30 Then
            Return 0
        EndIf
        jt_31 = (jm_getGroups_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_31 Then
            jt_31 = (jm_length_0(jm_getGroups_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_32 = jt_31
        If Not jt_32 Then
            jt_32 = (jm_length_0(jm_getGroups_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_32 Then
            Return 0
        EndIf
        jt_33 = (jm_getOptions_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_33 Then
            jt_33 = (jm_length_0(jm_getOptions_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_34 = jt_33
        If Not jt_34 Then
            jt_34 = (jm_length_0(jm_getOptions_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_34 Then
            Return 0
        EndIf
        jt_35 = (jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_35 Then
            jt_35 = (jm_length_0(jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_36 = jt_35
        If Not jt_36 Then
            jt_36 = (jm_length_0(jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_36 Then
            Return 0
        EndIf
        jt_37 = (jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_37 Then
            jt_37 = (jm_length_0(jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_38 = jt_37
        If Not jt_38 Then
            jt_38 = (jm_length_0(jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_38 Then
            Return 0
        EndIf
        Return 1
        Exit
    Forever
    jt_39 = (jexc <> 0)
    If jt_39 Then
        jt_39 = (jr_catch(jcid_Exception))
    EndIf
    If jt_39 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicItemValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(BasicItemValidation__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicItemValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, jt_1%, l_stringValidationUtil%, jt_2%, jt_3%, jt_4%, jt_5%
    Local jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%, jt_12%, jt_13%, jt_14%, jt_15%, jt_16%
    Local jt_17%, jt_18%, jt_19%, jt_20%, jt_21%, jt_22%, jt_23%, jt_24%, jt_25%, jt_26%, jt_27%
    Local jt_28%, jt_29%, jt_30%, jt_31%, jt_32%, jt_33%, jt_34%, jt_35%, jt_36%, jt_37%, jt_38%
    Local jt_39%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_getId_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(jm_getId_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(jm_getId_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_1 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_5267c5e7d210cbb6), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_2 = (jm_getId_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_2 Then
            jt_2 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getId_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_2 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_902d46dffacbb3ac))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_3 = (jm_getNumber_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_3 Then
            jt_3 = (jm_length_0(jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_4 = jt_3
        If Not jt_4 Then
            jt_4 = (jm_length_0(jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_4 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_9f97bee6374d31ff), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_5 = (jm_getNumber_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_5 Then
            jt_5 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getNumber_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_5 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5b201dcb22fcb211))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_6 = (jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_6 Then
            jt_6 = (jm_length_0(jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_7 = jt_6
        If Not jt_7 Then
            jt_7 = (jm_length_0(jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_7 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_b48d2cf5e8a86c60), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_8 = (jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_8 Then
            jt_8 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getInBaskets_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_8 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_21d50aac800ea649))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_9 = (jm_getWeight_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_9 Then
            jt_9 = (jm_length_0(jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_10 = jt_9
        If Not jt_10 Then
            jt_10 = (jm_length_0(jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) > BasicItemValidation__uget_MAXWEIGHT(this))
        EndIf
        If jt_10 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_fcb67b5bbc6c6284), jr_strOfLong(BasicItemValidation__uget_MAXWEIGHT(this))), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_11 = (jm_getWeight_0(BasicItemValidation__uget_itemInterface(this)) <> 0)
        If jt_11 Then
            jt_11 = (jm_isNumber_1__hS(l_stringValidationUtil, jm_getWeight_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_11 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c9853c3c6343f2a7))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_12 = (jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_12 Then
            jt_12 = (jm_length_0(jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_13 = jt_12
        If Not jt_13 Then
            jt_13 = (jm_length_0(jm_getEnabled_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_13 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_99e9a814ac880d4d), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_14 = (jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_14 Then
            jt_14 = (jm_length_0(jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_15 = jt_14
        If Not jt_15 Then
            jt_15 = (jm_length_0(jm_getNewOrUsed_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_15 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_4105b5b58911f06d), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_16 = (jm_getSummary_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_16 Then
            jt_16 = (jm_length_0(jm_getSummary_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_17 = jt_16
        If Not jt_17 Then
            jt_17 = (jm_length_0(jm_getSummary_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_17 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_011841b2d35407c8), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_18 = (jm_getDescription_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_18 Then
            jt_18 = (jm_length_0(jm_getDescription_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_19 = jt_18
        If Not jt_19 Then
            jt_19 = (jm_length_0(jm_getDescription_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_19 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_32cf9669310b3ddd), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_20 = (jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_20 Then
            jt_20 = (jm_length_0(jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_21 = jt_20
        If Not jt_21 Then
            jt_21 = (jm_length_0(jm_getKeywords_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_21 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_1275e0463c8d870f), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_22 = (jm_getCategory_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_22 Then
            jt_22 = (jm_length_0(jm_getCategory_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_23 = jt_22
        If Not jt_23 Then
            jt_23 = (jm_length_0(jm_getCategory_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_23 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_090d8bd22ce077f4), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_24 = (jm_getType_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_24 Then
            jt_24 = (jm_length_0(jm_getType_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_25 = jt_24
        If Not jt_25 Then
            jt_25 = (jm_length_0(jm_getType_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_25 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_aca5ecb135fca683), jr_strOfLong(AbSqlData__sget_MAXSTRING())), jr_str(jls_31ba3e87fd90fc08)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_26 = (jm_getPrice_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_26 Then
            jt_26 = (jm_isValid_0(jm_getPrice_0(BasicItemValidation__uget_itemInterface(this))) = 0)
        EndIf
        If jt_26 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_64c133ec73790f48), jr_strOfLong(BasicItemValidation__uget_MAXPRICE(this))), jr_str(jls_76fdc3ea2534e762)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_27 = (jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_27 Then
            jt_27 = (jm_length_0(jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_28 = jt_27
        If Not jt_28 Then
            jt_28 = (jm_length_0(jm_getCustoms_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_28 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_be466bae9b3afb20), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_29 = (jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_29 Then
            jt_29 = (jm_length_0(jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_30 = jt_29
        If Not jt_30 Then
            jt_30 = (jm_length_0(jm_getDownloads_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_30 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_70721be5ff9433e9), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_31 = (jm_getGroups_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_31 Then
            jt_31 = (jm_length_0(jm_getGroups_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_32 = jt_31
        If Not jt_32 Then
            jt_32 = (jm_length_0(jm_getGroups_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_32 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_8d541d878f83039b), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_33 = (jm_getOptions_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_33 Then
            jt_33 = (jm_length_0(jm_getOptions_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_34 = jt_33
        If Not jt_34 Then
            jt_34 = (jm_length_0(jm_getOptions_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_34 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_0d6a4b0bce776163), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_35 = (jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_35 Then
            jt_35 = (jm_length_0(jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_36 = jt_35
        If Not jt_36 Then
            jt_36 = (jm_length_0(jm_getPermissions_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_36 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_b405edeaeacb983d), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_37 = (jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this)) = 0)
        If Not jt_37 Then
            jt_37 = (jm_length_0(jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this))) < 1)
        EndIf
        jt_38 = jt_37
        If Not jt_38 Then
            jt_38 = (jm_length_0(jm_getSpecials_0(BasicItemValidation__uget_itemInterface(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_38 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_65f274c55f1617cd), jr_strOfLong(AbSqlData__sget_MAXNUM())), jr_str(jls_f1d72af5de66c08e)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_39 = (jexc <> 0)
    If jt_39 Then
        jt_39 = (jr_catch(jcid_Exception))
    EndIf
    If jt_39 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(BasicItemValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicItemValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BasicItemValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_011841b2d35407c8 "Summary value is invalid. Must be < "
; jstr jls_090d8bd22ce077f4 "Category value is invalid. Must be < "
; jstr jls_0d6a4b0bce776163 "Option item value is invalid. Must be number < "
; jstr jls_1275e0463c8d870f "Keywords value is invalid. Must be < "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_21d50aac800ea649 "In Baskets value is not a valid number.<br />"
; jstr jls_31ba3e87fd90fc08 " and > 0 characters long.<br />"
; jstr jls_32cf9669310b3ddd "Description value is invalid. Must be < "
; jstr jls_4105b5b58911f06d "New Or Used value is invalid. Must be < "
; jstr jls_5267c5e7d210cbb6 "Id is invalid. Must be number < "
; jstr jls_5b201dcb22fcb211 "Number of items value is not a valid number.<br />"
; jstr jls_64c133ec73790f48 "Price value is invalid. Must be < "
; jstr jls_65f274c55f1617cd "Special item value is invalid. Must be number < "
; jstr jls_70721be5ff9433e9 "Downloadable item value is invalid. Must be number < "
; jstr jls_76fdc3ea2534e762 " and > 0 in length.<br />"
; jstr jls_8d541d878f83039b "Group item value is invalid. Must be number < "
; jstr jls_902d46dffacbb3ac "Id is invalid. Must be > 0.<br />"
; jstr jls_99e9a814ac880d4d "For Sale value is invalid. Must be < "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_9f97bee6374d31ff "Number of items is invalid. Must be number < "
; jstr jls_aca5ecb135fca683 "Type value is invalid. Must be < "
; jstr jls_b405edeaeacb983d "Permission item value is invalid. Must be number < "
; jstr jls_b48d2cf5e8a86c60 "Number in baskets is invalid. Must be < "
; jstr jls_be466bae9b3afb20 "Custom items value is invalid. Must be number < "
; jstr jls_c9853c3c6343f2a7 "Weight value is not a valid number.<br />"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"
; jstr jls_f1d72af5de66c08e " and > 0 digits.<br />"
; jstr jls_fcb67b5bbc6c6284 "Weight value is invalid. Must be < "

