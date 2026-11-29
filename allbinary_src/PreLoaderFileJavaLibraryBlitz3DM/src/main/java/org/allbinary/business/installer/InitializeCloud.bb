; jpackage org.allbinary.business.installer
; jclass InitializeCloud extends Object
; jfield InitializeCloud logUtil
Global InitializeCloud__sinit% = 0
Global InitializeCloud__sv_CLOUD% = 0
Function InitializeCloud__sget_CLOUD%()
    InitializeCloud__clinit()
    Return InitializeCloud__sv_CLOUD
    Return 0
End Function
Function InitializeCloud__sset_CLOUD%(v%)
    InitializeCloud__clinit()
    InitializeCloud__sv_CLOUD = v
    Return v
    Return 0
End Function
Global InitializeCloud__sv_CLOUD_UPDATE% = 0
Function InitializeCloud__sget_CLOUD_UPDATE%()
    InitializeCloud__clinit()
    Return InitializeCloud__sv_CLOUD_UPDATE
    Return 0
End Function
Function InitializeCloud__sset_CLOUD_UPDATE%(v%)
    InitializeCloud__clinit()
    InitializeCloud__sv_CLOUD_UPDATE = v
    Return v
    Return 0
End Function
Function InitializeCloud__clinit%()
    If (InitializeCloud__sinit <> 0) Then
        Return 0
    EndIf
    InitializeCloud__sinit = 1
    Object__clinit()
    InitializeCloud__sv_CLOUD = jr_str(jls_e065d4959395d1de)
    InitializeCloud__sv_CLOUD_UPDATE = jr_str(jls_162f36ef4c39ca01)
    Return 0
    Return 0
End Function
Function InitializeCloud__initFields%(this%)
    InitializeCloud__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitializeCloud__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InitializeCloud__initFields(this)
    Return 0
    Return 0
End Function
Function InitializeCloud__new_0%()
    Local this%
    InitializeCloud__clinit()
    this = jnew(jcid_InitializeCloud, jsize_InitializeCloud)
    InitializeCloud__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitializeCloud__m_initialize_5__pSZZII%(this%, p_cloud%, p_overwriteNewer%, p_overwriteAll%, p_current%, p_total%)
    Local l_cloud%, l_overwriteNewer%, l_overwriteAll%, l_current%, l_total%, l_stringBuffer%
    Local l_path%, l_realPath%, l_file%, l_fileBasicArrayList%, l_size%, l_portion%, l_start%
    Local l_end%, l_nextFile%, l_index%, jfirst_N71550%, jt_0%, l_e%
    l_cloud = p_cloud
    l_overwriteNewer = p_overwriteNewer
    l_overwriteAll = p_overwriteAll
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
            jm_append_1__hS(l_stringBuffer, l_cloud)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_DATA_PATH(PATH_GLOBALS__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_path = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_realPath = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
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
            jm_putF_3__hSOS(InitializeCloud__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_7e1eb1b920237786))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nextFile = 0
            l_index = l_start
            jfirst_N71550 = 1
            Repeat
                If (Not jfirst_N71550) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N71550 = 0
                If (Not (l_index < l_end)) Then
                    Exit
                EndIf
                l_nextFile = jm_get_1__hI(l_fileBasicArrayList, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isDirectory_0(l_nextFile) <> 0) Then
                Else
                    jm_copyToCloud_6__hOOOSZZ(FileUtil__s_getInstance_0(), l_nextFile, l_path, l_realPath, l_cloud, l_overwriteNewer, l_overwriteAll)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InitializeCloud__uget_logUtil(this), jr_str(jls_90b1d093b25c2098), this, jr_str(jls_7e1eb1b920237786))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(InitializeCloud__uget_logUtil(this), jr_str(jls_b09c61fe0f742253), this, jr_str(jls_7e1eb1b920237786), l_e)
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
; jstr jls_162f36ef4c39ca01 "cloudupdate/"
; jstr jls_1828b8753d816332 " BasicArrayList: "
; jstr jls_2edd541db8cdb84a "Searched: "
; jstr jls_37feedb97fdfb733 "com.vobject.appengine.java.io"
; jstr jls_7e1eb1b920237786 "initialize()"
; jstr jls_90b1d093b25c2098 "Copied Files To Cloud"
; jstr jls_b09c61fe0f742253 "Unable to copy installer files into cloud"
; jstr jls_bbefcb604b33ca95 " Section: "
; jstr jls_e065d4959395d1de "cloud/"
; jstr jls_f574aa2039805a9c " - "

