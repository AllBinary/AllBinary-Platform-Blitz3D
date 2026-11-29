; jpackage org.allbinary.business.installer
; jclass DeleteCloud extends Object
; jfield DeleteCloud logUtil
Global DeleteCloud__sinit% = 0
Function DeleteCloud__clinit%()
    If (DeleteCloud__sinit <> 0) Then
        Return 0
    EndIf
    DeleteCloud__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DeleteCloud__initFields%(this%)
    DeleteCloud__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteCloud__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteCloud__initFields(this)
    Return 0
    Return 0
End Function
Function DeleteCloud__new_0%()
    Local this%
    DeleteCloud__clinit()
    this = jnew(jcid_DeleteCloud, jsize_DeleteCloud)
    DeleteCloud__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DeleteCloud__m_delete_3__pSII%(this%, p_prePath%, p_current%, p_total%)
    Local l_prePath%, l_current%, l_total%, l_stringBuffer%, l_path%, l_file%, l_fileBasicArrayList%
    Local l_size%, l_portion%, l_start%, l_end%, l_nextFile%, l_index%, jfirst_N70285%, jt_0%
    Local l_e%, jt_1%
    l_prePath = p_prePath
    l_current = p_current
    l_total = p_total
    Repeat
        If (jm_isType_1__hS(AbIOSystem__s_getInstance_0(), jr_str(jls_37feedb97fdfb733)) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_prePath)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_path = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_file = AbFile__s_createAbFileFromAbPath_1__hO(l_path)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_fileBasicArrayList = jm_search_2__hOZ(Directory__s_getInstance_0(), l_file, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_fileBasicArrayList)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2edd541db8cdb84a))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toFileSystemString_0(l_path))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1828b8753d816332))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_portion = (jidiv(l_size, l_total) + 1)
            l_start = (l_portion * l_current)
            l_end = (l_start + l_portion)
            If (l_end > l_size) Then
                l_end = l_size
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_bbefcb604b33ca95))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_start)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f574aa2039805a9c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_end)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(DeleteCloud__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_7e1eb1b920237786))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nextFile = 0
            l_index = l_start
            jfirst_N70285 = 1
            Repeat
                If (Not jfirst_N70285) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N70285 = 0
                If (Not (l_index < l_end)) Then
                    Exit
                EndIf
                l_nextFile = jm_get_1__hI(l_fileBasicArrayList, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Repeat
                    If (jm_indexOf_1__hS(jm_getPath_0(l_nextFile), jgetf_FILE(FileUploadData__s_getInstance_0())) < 0) Then
                        jm_delete_0(l_nextFile)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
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
                EndIf
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(DeleteCloud__uget_logUtil(this), jr_str(jls_d8d96761d598a5a6), this, jr_str(jls_7e1eb1b920237786))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(DeleteCloud__uget_logUtil(this), jr_str(jls_b09c61fe0f742253), this, jr_str(jls_7e1eb1b920237786), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1828b8753d816332 " BasicArrayList: "
; jstr jls_2edd541db8cdb84a "Searched: "
; jstr jls_37feedb97fdfb733 "com.vobject.appengine.java.io"
; jstr jls_7e1eb1b920237786 "initialize()"
; jstr jls_b09c61fe0f742253 "Unable to copy installer files into cloud"
; jstr jls_bbefcb604b33ca95 " Section: "
; jstr jls_d8d96761d598a5a6 "Deleted Files From Cloud"
; jstr jls_f574aa2039805a9c " - "

