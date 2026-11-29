; jpackage org.allbinary.business.user.commerce.inventory.item.download
; jclass DownloadableItemValidation extends Validation
; jfield DownloadableItemValidation logUtil downloadableItem
Global DownloadableItemValidation__sinit% = 0
Function DownloadableItemValidation__clinit%()
    If (DownloadableItemValidation__sinit <> 0) Then
        Return 0
    EndIf
    DownloadableItemValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function DownloadableItemValidation__initFields%(this%)
    DownloadableItemValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableItemValidation__init_1%(this%, p_downloadableItem%)
    Local l_downloadableItem%
    l_downloadableItem = p_downloadableItem
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableItemValidation__initFields(this)
    DownloadableItemValidation__uset_downloadableItem(this, l_downloadableItem)
    Return 0
    Return 0
End Function
Function DownloadableItemValidation__new_1%(p_downloadableItem%)
    Local this%
    DownloadableItemValidation__clinit()
    this = jnew(jcid_DownloadableItemValidation, jsize_DownloadableItemValidation)
    DownloadableItemValidation__init_1(this, p_downloadableItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableItemValidation__m_isValid_0%(this%)
    Local jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, jt_11%
    Local jt_12%, l_size%, jt_13%, jt_14%, jt_15%, jt_16%, l_e%
    Repeat
        jt_0 = (jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_1 Then
            Return 0
        EndIf
        jt_2 = (jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this)) <> 0)
        If jt_2 Then
            jt_2 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) = 0)
        EndIf
        If jt_2 Then
            Return 0
        EndIf
        jt_3 = (jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_3 Then
            jt_3 = (jm_length_0(jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_4 = jt_3
        If Not jt_4 Then
            jt_4 = (jm_length_0(jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_4 Then
            Return 0
        EndIf
        jt_5 = (jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_5 Then
            jt_5 = (jm_length_0(jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_6 = jt_5
        If Not jt_6 Then
            jt_6 = (jm_length_0(jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_6 Then
            Return 0
        EndIf
        jt_7 = (jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_7 Then
            jt_7 = (jm_length_0(jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this))) < 0)
        EndIf
        jt_8 = jt_7
        If Not jt_8 Then
            jt_8 = (jm_length_0(jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_8 Then
            Return 0
        EndIf
        jt_9 = (jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_9 Then
            jt_9 = (jm_length_0(jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_10 = jt_9
        If Not jt_10 Then
            jt_10 = (jm_length_0(jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_10 Then
            Return 0
        EndIf
        jt_11 = (jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_11 Then
            jt_11 = (jm_length_0(jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_12 = jt_11
        If Not jt_12 Then
            jt_12 = (jm_length_0(jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_12 Then
            Return 0
        EndIf
        If (jm_getSize_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            Return 0
        Else
            l_size = jm_toString_0(jm_getSize_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_13 = (jm_length_0(l_size) < 1)
            If Not jt_13 Then
                jt_13 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_13 Then
                Return 0
            EndIf
        EndIf
        If (jm_getValidTime_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            Return 0
        Else
            l_size = jm_toString_0(jm_getValidTime_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_14 = (jm_length_0(l_size) < 1)
            If Not jt_14 Then
                jt_14 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_14 Then
                Return 0
            EndIf
        EndIf
        If (jm_getRetries_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            Return 0
        Else
            l_size = jm_toString_0(jm_getRetries_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_15 = (jm_length_0(l_size) < 1)
            If Not jt_15 Then
                jt_15 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_15 Then
                Return 0
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_16 = (jexc <> 0)
    If jt_16 Then
        jt_16 = (jr_catch(jcid_Exception))
    EndIf
    If jt_16 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadableItemValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(DownloadableItemValidation__uget_commonStrings(this)), l_e)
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
Function DownloadableItemValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    Local jt_10%, jt_11%, jt_12%, l_size%, jt_13%, jt_14%, jt_15%, jt_16%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXNUM())
        EndIf
        If jt_1 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5267c5e7d210cbb6))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXNUM())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_986d8e49eb5571c5))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_2 = (jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this)) <> 0)
        If jt_2 Then
            jt_2 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), jm_getId_0(DownloadableItemValidation__uget_downloadableItem(this))) = 0)
        EndIf
        If jt_2 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_bee5a316e98ee143))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_3 = (jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_3 Then
            jt_3 = (jm_length_0(jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_4 = jt_3
        If Not jt_4 Then
            jt_4 = (jm_length_0(jm_getSystem_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_4 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_9458942d482391cc))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXSTRING())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ddfa4a1c9c1b3d37))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_5 = (jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_5 Then
            jt_5 = (jm_length_0(jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_6 = jt_5
        If Not jt_6 Then
            jt_6 = (jm_length_0(jm_getPlatform_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_6 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1fd8e91cf6f073a3))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXSTRING())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ddfa4a1c9c1b3d37))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_7 = (jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_7 Then
            jt_7 = (jm_length_0(jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this))) < 0)
        EndIf
        jt_8 = jt_7
        If Not jt_8 Then
            jt_8 = (jm_length_0(jm_getSpecialName_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_8 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_515c465cf0b47b92))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXSTRING())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ddfa4a1c9c1b3d37))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_9 = (jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_9 Then
            jt_9 = (jm_length_0(jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this))) < 1)
        EndIf
        jt_10 = jt_9
        If Not jt_10 Then
            jt_10 = (jm_length_0(jm_getVersion_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXSTRING())
        EndIf
        If jt_10 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ba99a2b3e2172df9))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXSTRING())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_ddfa4a1c9c1b3d37))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_11 = (jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0)
        If Not jt_11 Then
            jt_11 = (jm_length_0(jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this))) < 0)
        EndIf
        jt_12 = jt_11
        If Not jt_12 Then
            jt_12 = (jm_length_0(jm_getChanges_0(DownloadableItemValidation__uget_downloadableItem(this))) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_12 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_4bcf6be2b1ca82b9))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXBLOB())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c792664f2b978bb8))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_getSize_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_a70b664faf2ca0cb))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_size = jm_toString_0(jm_getSize_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_13 = (jm_length_0(l_size) < 1)
            If Not jt_13 Then
                jt_13 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_13 Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c823d71109e4b5e9))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXNUM())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_986d8e49eb5571c5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jm_getValidTime_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_6d669cdfcd992c6a))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_size = jm_toString_0(jm_getValidTime_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_14 = (jm_length_0(l_size) < 1)
            If Not jt_14 Then
                jt_14 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_14 Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_2cdf2ba2749773ba))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXNUM())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_986d8e49eb5571c5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jm_getRetries_0(DownloadableItemValidation__uget_downloadableItem(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_7d79e084de6a5326))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_size = jm_toString_0(jm_getRetries_0(DownloadableItemValidation__uget_downloadableItem(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_15 = (jm_length_0(l_size) < 1)
            If Not jt_15 Then
                jt_15 = (jm_length_0(l_size) > AbSqlData__sget_MAXNUM())
            EndIf
            If jt_15 Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_b5eb043c00b78bde))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXNUM())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_986d8e49eb5571c5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_16 = (jexc <> 0)
    If jt_16 Then
        jt_16 = (jr_catch(jcid_Exception))
    EndIf
    If jt_16 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DownloadableItemValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function DownloadableItemValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DownloadableItemValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_1fd8e91cf6f073a3 "Platform value is invalid. Must be < "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_2cdf2ba2749773ba "Valid Time is invalid. Must be number < "
; jstr jls_4bcf6be2b1ca82b9 "Changes value is invalid. Must be < "
; jstr jls_515c465cf0b47b92 "Special Name value is invalid. Must be < "
; jstr jls_5267c5e7d210cbb6 "Id is invalid. Must be number < "
; jstr jls_6d669cdfcd992c6a "Valid Time is null"
; jstr jls_7d79e084de6a5326 "Retries is null"
; jstr jls_9458942d482391cc "System value is invalid. Must be < "
; jstr jls_986d8e49eb5571c5 " and > 0 digits.<br/>"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a70b664faf2ca0cb "File Size is null"
; jstr jls_b5eb043c00b78bde "Retries is invalid. Must be number < "
; jstr jls_ba99a2b3e2172df9 "Version value is invalid. Must be < "
; jstr jls_bee5a316e98ee143 "Id is invalid. Must be > 0.<br/>"
; jstr jls_c792664f2b978bb8 " and >= 0 characters long.<br/>"
; jstr jls_c823d71109e4b5e9 "File Size is invalid. Must be number < "
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ddfa4a1c9c1b3d37 " and > 0 characters long.<br/>"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

