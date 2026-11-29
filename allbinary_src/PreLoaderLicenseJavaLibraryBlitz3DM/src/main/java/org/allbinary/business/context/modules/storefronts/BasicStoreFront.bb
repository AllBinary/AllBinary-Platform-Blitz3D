; jpackage org.allbinary.business.context.modules.storefronts
; jclass BasicStoreFront extends Object implements BasicStoreFrontInterface
; jfield BasicStoreFront name userName basketName homeHostName homeHostNamePath hostName hostNamePath testHomeHostName testHomeHostNamePath testHostName testHostNamePath imagePath staticPath categoryPath inventoryControl subStores tagLocation packageLocation ftp ftpPath ftpUserName ftpPassword testFtp testFtpPath testFtpUserName testFtpPassword timeCreated lastModified
Global BasicStoreFront__sinit% = 0
Function BasicStoreFront__clinit%()
    If (BasicStoreFront__sinit <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicStoreFront__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicStoreFront__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__initFields(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__new_0%()
    Local this%
    BasicStoreFront__clinit()
    this = jnew(jcid_BasicStoreFront, jsize_BasicStoreFront)
    BasicStoreFront__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicStoreFront__init_1%(this%, p_storeHashMap%)
    Local l_storeHashMap%, l_storeFrontData%
    l_storeHashMap = p_storeHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__initFields(this)
    l_storeFrontData = StoreFrontData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_name(this, jm_get_1__hS(l_storeHashMap, jgetf_NAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_userName(this, jm_get_1__hS(l_storeHashMap, UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_basketName(this, jm_get_1__hS(l_storeHashMap, jgetf_NAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_homeHostName(this, jm_get_1__hS(l_storeHashMap, jgetf_HOMEHOSTNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_homeHostNamePath(this, jm_get_1__hS(l_storeHashMap, jgetf_HOMEHOSTNAMEPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_hostName(this, jm_get_1__hS(l_storeHashMap, jgetf_HOSTNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_hostNamePath(this, jm_get_1__hS(l_storeHashMap, jgetf_HOSTNAMEPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testHomeHostName(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTHOMEHOSTNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testHomeHostNamePath(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTHOMEHOSTNAMEPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testHostName(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTHOSTNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testHostNamePath(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTHOSTNAMEPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_imagePath(this, jm_get_1__hS(l_storeHashMap, jgetf_IMAGEPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_staticPath(this, jm_get_1__hS(l_storeHashMap, jgetf_STATICPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_categoryPath(this, jm_get_1__hS(l_storeHashMap, jgetf_CATEGORYPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_inventoryControl(this, jm_get_1__hS(l_storeHashMap, jgetf_INVENTORYCONTROL(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_subStores(this, jm_get_1__hS(l_storeHashMap, jgetf_SUBSTORES(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_tagLocation(this, jm_get_1__hS(l_storeHashMap, jgetf_TAGLOCATION(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_packageLocation(this, jm_get_1__hS(l_storeHashMap, jgetf_PACKAGELOCATION(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_ftp(this, jm_get_1__hS(l_storeHashMap, jgetf_FTP(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_ftpPath(this, jm_get_1__hS(l_storeHashMap, jgetf_FTPPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_ftpUserName(this, jm_get_1__hS(l_storeHashMap, jgetf_FTPUSERNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_ftpPassword(this, jm_get_1__hS(l_storeHashMap, jgetf_FTPPASSWORD(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testFtp(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTFTP(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testFtpPath(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTFTPPATH(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testFtpUserName(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTFTPUSERNAME(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_testFtpPassword(this, jm_get_1__hS(l_storeHashMap, jgetf_TESTFTPPASSWORD(l_storeFrontData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_timeCreated(this, jm_get_1__hS(l_storeHashMap, jgetf_TIMECREATED(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicStoreFront__uset_lastModified(this, jm_get_1__hS(l_storeHashMap, jgetf_LASTMODIFIED(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicStoreFront__new_1%(p_storeHashMap%)
    Local this%
    BasicStoreFront__clinit()
    this = jnew(jcid_BasicStoreFront, jsize_BasicStoreFront)
    BasicStoreFront__init_1(this, p_storeHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicStoreFront__m_getTestHtmlPath_0%(this%)
    Return (URLGLOBALS__s_getTestHtmlPath_0() + jm_getCurrentHostNamePath_0(this))
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getCurrentHostName_0%(this%)
    Local l_location%
    l_location = 0
    If (URLGLOBALS__s_isTestingMode_0() <> 0) Then
        l_location = jm_getTestHostName_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_location = jm_getHostName_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_location
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getCurrentHostNamePath_0%(this%)
    Local l_location%
    l_location = 0
    If (URLGLOBALS__s_isTestingMode_0() <> 0) Then
        l_location = jm_getTestHostNamePath_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_location = jm_getHostNamePath_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_location
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getCurrentHomeHostName_0%(this%)
    Local l_location%
    l_location = 0
    If (URLGLOBALS__s_isTestingMode_0() <> 0) Then
        l_location = jm_getTestHomeHostName_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_location = jm_getHomeHostName_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_location
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getCurrentHomeHostNamePath_0%(this%)
    Local l_location%
    l_location = 0
    If (URLGLOBALS__s_isTestingMode_0() <> 0) Then
        l_location = jm_getTestHomeHostNamePath_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_location = jm_getHomeHostNamePath_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_location
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getName_0%(this%)
    Return BasicStoreFront__uget_name(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getUserName_0%(this%)
    Return BasicStoreFront__uget_userName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getBasketName_0%(this%)
    Return BasicStoreFront__uget_basketName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getHomeHostName_0%(this%)
    Return BasicStoreFront__uget_homeHostName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getHomeHostNamePath_0%(this%)
    Return BasicStoreFront__uget_homeHostNamePath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getHostName_0%(this%)
    Return BasicStoreFront__uget_hostName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getHostNamePath_0%(this%)
    Return BasicStoreFront__uget_hostNamePath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestHomeHostName_0%(this%)
    Return BasicStoreFront__uget_testHomeHostName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestHomeHostNamePath_0%(this%)
    Return BasicStoreFront__uget_testHomeHostNamePath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestHostName_0%(this%)
    Return BasicStoreFront__uget_testHostName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestHostNamePath_0%(this%)
    Return BasicStoreFront__uget_testHostNamePath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getStaticPath_0%(this%)
    Return BasicStoreFront__uget_staticPath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getCategoryPath_0%(this%)
    Return BasicStoreFront__uget_categoryPath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getInventoryControl_0%(this%)
    Return BasicStoreFront__uget_inventoryControl(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getSubStores_0%(this%)
    Local l_tokenizer%, l_subStoreVector%, jt_0%, l_e%
    Repeat
        l_tokenizer = Tokenizer__new_1(jgetf_SEMICOLON(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_subStoreVector = jm_getTokensFromString_2__hSO(l_tokenizer, BasicStoreFront__uget_subStores(this), BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_subStoreVector
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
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
Function BasicStoreFront__m_getTagLocation_0%(this%)
    Return BasicStoreFront__uget_tagLocation(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getPackageLocation_0%(this%)
    Return BasicStoreFront__uget_packageLocation(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getFtp_0%(this%)
    Return BasicStoreFront__uget_ftp(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getFtpUserName_0%(this%)
    Return BasicStoreFront__uget_ftpUserName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getFtpPassword_0%(this%)
    Return BasicStoreFront__uget_ftpPassword(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestFtp_0%(this%)
    Return BasicStoreFront__uget_testFtp(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestFtpUserName_0%(this%)
    Return BasicStoreFront__uget_testFtpUserName(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestFtpPassword_0%(this%)
    Return BasicStoreFront__uget_testFtpPassword(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getFtpPath_0%(this%)
    Return BasicStoreFront__uget_ftpPath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTestFtpPath_0%(this%)
    Return BasicStoreFront__uget_testFtpPath(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getTimeCreated_0%(this%)
    Return BasicStoreFront__uget_timeCreated(this)
    Return 0
    Return 0
End Function
Function BasicStoreFront__m_getLastModified_0%(this%)
    Return BasicStoreFront__uget_lastModified(this)
    Return 0
    Return 0
End Function

