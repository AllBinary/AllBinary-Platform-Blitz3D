; jpackage org.allbinary.business.init
; jclass LicenseInitInfoUtil extends Object
; jfield LicenseInitInfoUtil logUtil stringUtil INITFILENAME ABOUT PRIVACY_POLICY filePath
Global LicenseInitInfoUtil__sinit% = 0
Global LicenseInitInfoUtil__sv_instance% = 0
Function LicenseInitInfoUtil__sget_instance%()
    LicenseInitInfoUtil__clinit()
    Return LicenseInitInfoUtil__sv_instance
    Return 0
End Function
Function LicenseInitInfoUtil__sset_instance%(v%)
    LicenseInitInfoUtil__clinit()
    LicenseInitInfoUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LicenseInitInfoUtil__clinit%()
    If (LicenseInitInfoUtil__sinit <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__sinit = 1
    Object__clinit()
    LicenseInitInfoUtil__sv_instance = LicenseInitInfoUtil__new_0()
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__initFields%(this%)
    LicenseInitInfoUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_INITFILENAME(this, jr_str(jls_243c1fd5a0a688e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_ABOUT(this, jr_str(jls_46b3931b9959c927))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_PRIVACY_POLICY(this, jr_str(jls_532ff634fe288b15))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseInitInfoUtil__uset_filePath(this, jgetf_EMPTY_STRING(LicenseInitInfoUtil__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LicenseInitInfoUtil__initFields(this)
    Return 0
End Function
Function LicenseInitInfoUtil__new_0%()
    Local this%
    LicenseInitInfoUtil__clinit()
    this = jnew(jcid_LicenseInitInfoUtil, jsize_LicenseInitInfoUtil)
    LicenseInitInfoUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseInitInfoUtil__s_getInstance_0%()
    LicenseInitInfoUtil__clinit()
    Return LicenseInitInfoUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_setFilePath_1__pS%(this%, p_filePath%)
    Local l_filePath%
    l_filePath = p_filePath
    LicenseInitInfoUtil__uset_filePath(this, l_filePath)
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_write_1__pO%(this%, p_initData%)
    Local l_initData%, l_tsUtil%, l_dataOutputStream%, l_licenseIdCrypted%, l_numberOfLicenseServers%
    Local l_licenseServerCrypted%, l_index%, jfirst_N71528%, jt_0%, l_e%
    l_initData = p_initData
    If (LicenseInitInfoUtil__uget_filePath(this) = jgetf_EMPTY_STRING(LicenseInitInfoUtil__uget_stringUtil(this))) Then
        LicenseInitInfoUtil__uset_filePath(this, jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Repeat
        l_tsUtil = TsUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_dataOutputStream = jm_getInstance_2__hSS(DataOutputStreamFactory__s_getInstance_0(), LicenseInitInfoUtil__uget_filePath(this), LicenseInitInfoUtil__uget_INITFILENAME(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseIdCrypted = jm_getByteArray_1__hU(l_tsUtil, jm_encrypt_1__hS(WeakCrypt__new_1(1), jm_getLicenseId_0(l_initData)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_licenseIdCrypted))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_numberOfLicenseServers = jm_getNumberOfServers_0(l_initData)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeInt_1__hI(l_dataOutputStream, l_numberOfLicenseServers)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseServerCrypted = 0
        l_index = 0
        jfirst_N71528 = 1
        Repeat
            If (Not jfirst_N71528) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71528 = 0
            If (Not (l_index < l_numberOfLicenseServers)) Then
                Exit
            EndIf
            l_licenseServerCrypted = jm_getByteArray_1__hU(l_tsUtil, jm_encrypt_1__hS(WeakCrypt__new_1(3), jm_getServer_1__hI(l_initData, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_dataOutputStream, DatabaseEncoder__s_encode_1__hA(l_licenseServerCrypted))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
        jm_put_4__hSOSU(LicenseInitInfoUtil__uget_logUtil(this), jr_concat(jr_str(jls_b2c4679533f8dc89), LicenseInitInfoUtil__uget_INITFILENAME(this)), this, jr_str(jls_efb2a684e4afb7d5), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_2__hSS(FileStreamFactory__s_getInstance_0(), LicenseInitInfoUtil__uget_filePath(this), LicenseInitInfoUtil__uget_INITFILENAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_read_0%(this%)
    Return jm_readAgain_1__hI(this, 0)
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_readAgain_1__pI%(this%, p_initializeCounter%)
    Local l_initializeCounter%, l_METHOD_NAME%, l_fileStreamFactory%, l_iFile%, l_iData%, l_initInfo%
    Local l_decodedByteArray%, l_licenseIdDecoded%, l_numberOfLicenseServers%, l_NEXT_FILE%
    Local l_licenseServerDecoded%, l_index%, jfirst_N72911%, jt_0%, l_e%, jt_1%, l_e2%
    l_initializeCounter = p_initializeCounter
    l_METHOD_NAME = jr_str(jls_133fd712f4ec75a6)
    If (LicenseInitInfoUtil__uget_filePath(this) = jgetf_EMPTY_STRING(LicenseInitInfoUtil__uget_stringUtil(this))) Then
        LicenseInitInfoUtil__uset_filePath(this, jr_concat(URLGLOBALS__s_getMainPath_0(), jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Repeat
        jm_putF_3__hSOS(LicenseInitInfoUtil__uget_logUtil(this), jr_concat(jr_str(jls_62040b15e9c51eb7), LicenseInitInfoUtil__uget_INITFILENAME(this)), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileStreamFactory = FileStreamFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_iFile = jm_getFileInputStreamInstance_2__hSS(l_fileStreamFactory, LicenseInitInfoUtil__uget_filePath(this), LicenseInitInfoUtil__uget_INITFILENAME(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_iFile <> 0) Then
            l_iData = AbDataInputStream__new_1(l_iFile)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_initInfo = LicenseInitInfo__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_decodedByteArray = DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_licenseIdDecoded = jr_newString1(l_decodedByteArray)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setLicenseId_1__hU(l_initInfo, jm_decrypt_1__hS(WeakCrypt__new_1(1), l_licenseIdDecoded))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_numberOfLicenseServers = jm_readInt_0(l_iData)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_NEXT_FILE = jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NEXT(CommonLabels__s_getInstance_0())), jr_str(jls_3010426499cd2c60)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_licenseServerDecoded = 0
            l_index = 0
            jfirst_N72911 = 1
            Repeat
                If (Not jfirst_N72911) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N72911 = 0
                If (Not (l_index < l_numberOfLicenseServers)) Then
                    Exit
                EndIf
                l_decodedByteArray = DatabaseEncoder__s_decode_1__hS(jm_readUTF_0(l_iData))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_licenseServerDecoded = jr_newString1(l_decodedByteArray)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setServer_2__hUI(l_initInfo, jm_decrypt_1__hS(WeakCrypt__new_1(3), l_licenseServerDecoded), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(LicenseInitInfoUtil__uget_logUtil(this), jr_concat(l_NEXT_FILE, jm_getServer_1__hI(l_initInfo, l_index)), this, l_METHOD_NAME)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_initInfo
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_5a05709a0c2fd55e), LicenseInitInfoUtil__uget_INITFILENAME(this))))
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
        Repeat
            jm_put_4__hSOSU(LicenseInitInfoUtil__uget_logUtil(this), jr_concat(jr_str(jls_b2c4679533f8dc89), LicenseInitInfoUtil__uget_INITFILENAME(this)), this, l_METHOD_NAME, l_e)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e2 = jexc
            jexc = 0
            jm_put_4__hSOSU(LicenseInitInfoUtil__uget_logUtil(this), jr_concat(jr_str(jls_f0ba5e56edc77ca1), LicenseInitInfoUtil__uget_INITFILENAME(this)), this, jr_str(jls_4b45863d00acc427), l_e2)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(jr_concat(jr_str(jls_fb29db8446cacd5f), LicenseInitInfoUtil__uget_INITFILENAME(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseInitInfoUtil__m_getFilePath_0%(this%)
    Return LicenseInitInfoUtil__uget_filePath(this)
    Return 0
    Return 0
End Function
; jstr jls_133fd712f4ec75a6 "readAgain"
; jstr jls_243c1fd5a0a688e9 "licenseinitdata.dat"
; jstr jls_3010426499cd2c60 " License Server From File: "
; jstr jls_46b3931b9959c927 "about"
; jstr jls_4b45863d00acc427 "readAgain()"
; jstr jls_532ff634fe288b15 "privacy_policy"
; jstr jls_5a05709a0c2fd55e "Could Not Load License InitInfo: "
; jstr jls_62040b15e9c51eb7 "LicenseInitInfo File: "
; jstr jls_b2c4679533f8dc89 "Command Failed: "
; jstr jls_efb2a684e4afb7d5 "write"
; jstr jls_f0ba5e56edc77ca1 "LicenseInitInfo Read Retry: "
; jstr jls_fb29db8446cacd5f "LicenseInitInfo Read Error: "

