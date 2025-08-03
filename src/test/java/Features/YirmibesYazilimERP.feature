@YirmibesYazilimERP
  Feature: YirmibesYazilim Erp Test Case

    @CorrectLogin
      Scenario Outline: Correct Username & Correct Password
      Given Admin at Login Page
      When Admin Write "<username>" for username field
      When Admin Write "<password>" for password field
      When Admin Click Login Button
      Then Admin Check Succesfull Login
      Examples:
        |username|password|
        |admin   |******  |

      @DashboardServiceBuying
      Scenario Outline: Correct Login & Service Buying
        Given Admin at Login Page
        When Admin Write "<username>" for username field
        When Admin Write "<password>" for password field
        When Admin Click Login Button
        When Admin Click ServiceBuying button
        When Admin Click Order Transactions button
        When Admin Click Order button
        When Admin add New Vendor Order
        When Admin Select Testing Cari
        When Admin Select Currency Price
        When Admin Select Currency Exchange Rate
        When Admin Check Succesfull New Order
        When Admin Save The Order
        Examples:
          |username|password|
          |admin   |******  |


        @DashboardService
        Scenario Outline: Correct Login & Managing Orders
          Given Admin at Login Page
          When Admin Write "<username>" for username field
          When Admin Write "<password>" for password field
          When Admin Click Login Button
          When Admin Click ServiceBuying button
          When Admin Click Order Transactions button
          Examples:
            |username|password|
            |admin   |******  |


          @DashboardUserManage
          Scenario Outline: Correct Login & Manage Users
            Given Admin at Login Page
            When Admin Write "<username>" for username field
            When Admin Write "<password>" for password field
            When Admin Click Login Button
            When Admin Click Definitions Button
            When Admin Click Users Button
            When Admin Add New User
            When Admin Write User Information
            Then Admin Click Save Button
            Examples:
              |username|password|
              |admin   |******  |


            @DashboardExportPage
            Scenario Outline: Correct Login & New Report and Manage this Report Page
              Given Admin at Login Page
              When Admin Write "<username>" for username field
              When Admin Write "<password>" for password field
              When Admin Offer for Export
              When Admin Click New Offer for Export
              When Admin Write Export Offer Information
              When Admin Add to Card Product
              Then Admin Send for Approval for Owner
              Examples:
                |username|password|
                |admin   |******  |


              # düzenlenecek
              @DashboardExportPageManageExport
              Scenario Outline: Correct Login & Export Page Reject New Exports
                When Admin Write "<username>" for username field
                When Admin Write "<password>" for password field
                When Admin Offer for Export
                When Admin Reject Selected Export
                When Admin Approval Selected Export
                Then Admin Check All Export
                Examples:
                |username|password|
                |admin   |******  |

                @DashboardExportPageSeeAllExport
                Scenario Outline: Correct Login & Export Page See All Export
                  When Admin Write "<username>" for username field
                  When Admin Write "<password>" for password field
                  When Admin Offer for Export
                  When Admin See All Export
                  Examples:
                    |username|password|
                    |admin   |******  |

                  @DashboardDepartmentBoard
                  Scenario Outline: Correct Login & Add New Department and See All Department
                    When Admin Write "<username>" for username field
                    When Admin Write "<password>" for password field
                    When Admin Click Login Button
                    When Admin Click Definitions Button
                    When Admin Click Department
                    When Admin Add new Department
                    When Admin Write Department Information and Save Departmant
                    Examples:
                      |username|password|
                      |admin   |******  |

                    @DashboardInvoiceNumbers
                    Scenario Outline: Correct Login & Add New Department and See All Department
                      When Admin Write "<username>" for username field
                      When Admin Write "<password>" for password field
                      When Admin Click Login Button
                      When Admin Click Definitions Button
                      When Admin Click Invoice Numbers
                      When Admin Create New Invoice
                      When Admin Write Invoice Information
                      Then Admin Check Created Information
                      Examples:
                        |username|password|
                        |admin   |******  |

                      @DashboardStockUpdate
                      Scenario Outline: Correct Login & Add New Department and See All Department
                        When Admin Write "<username>" for username field
                        When Admin Write "<password>" for password field
                        When Admin Click Login Button
                        When Admin Click Cards
                        When Admin Click Stock Cards
                        When Admin Create New Stock
                        When Admin Write Information for Stock
                        Then Admin Save The Stock
                        Examples:
                        |username|password|
                        |admin   |******  |

                        @DashboardAddNewPlasiyer
                        Scenario Outline: Correct Login & Add New Plasiyer Manage
                          When Admin Write "<username>" for username field
                          When Admin Write "<password>" for password field
                          When Admin Click Login Button
                          When Admin Click Cards
                          When Admin Click Plasiyer
                          When Admin Add New Plasiyer
                          When Admin Write for Plasiyer Information
                          When Admin Click Save Button for New Plasiyer
                          Then Admin Check All Plasiyer and Write PDF
                          Examples:
                          |username|password|
                          |admin   |******  |

                          @DashboardOrderRequest
                          Scenario Outline: Correct Login & Admin Manage Orders and Notification
                            When Admin Write "<username>" for username field
                            When Admin Write "<password>" for password field
                            When Admin Click Login Button
                            When Admin Click ServiceBuying button
                            When Admin Click Order Request
                            When Admin add New Order Request
                            When Admin Write Order Request Information
                            When Add Order Request Two
                            When Add Order Request Tree
                            Then Admin Check All Request List
                            Examples:
                            |username|password|
                            |admin   |******  |


                            # HATA : Sayfayi 1 - 2 - 3 degistikten sonra tekrar geri gelince
                            # (TEKLIF AL) butonu artik calismiyor (REDDET) butonu aktif calismakta
                            @DashboardRequestEvaluation
                            Scenario Outline: Correct Login & Owner Evaluation Request For Failed
                              When Admin Write "<username>" for username field
                              When Admin Write "<password>" for password field
                              When Admin Click Login Button
                              When Admin Click ServiceBuying button
                              When Admin Click Evaluation Request
                              When Admin Change Page or Change List Size
                              When Admin Evaluation All Request Approval or Reject Request
                              Then Admin Check Successfull Evaluation Request
                              Examples:
                                |username|password|
                                |admin   |******  |

                              # HATA : Sayfadaki Listeleme sayisini 25-50-100-250 yapinca yine
                              # (TEKLIF AL) butonu artik calismiyor (REDDET) butonu aktif calismakta
                              @DashboardRequestEvaluationReject
                              Scenario Outline: Correct Login & Owner Evaluation Request For Correctly
                                When Admin Write "<username>" for username field
                                When Admin Write "<password>" for password field
                                When Admin Click Login Button
                                When Admin Click ServiceBuying button
                                When Admin Click Evaluation Request
                                Then Admin Reject Request
                                Examples:
                                  |username|password|
                                  |admin   |******  |

                                @DashboardOfferPage
                                Scenario Outline: Correct Login & Technical Service / Personel Page
                                  When Admin Write "<username>" for username field
                                  When Admin Write "<password>" for password field
                                  When Admin Click Login Button
                                  When Admin Click Personel
                                  When Add New Personel
                                  When Admin Write Personel Information
                                  Then Admin Check All New Personel
                                  Examples:
                                    |username|password|
                                    |admin   |******  |

                                  @DashboardServiceType
                                  Scenario Outline: Correct Login & Technical Service / Service Type Page
                                    When Admin Write "<username>" for username field
                                    When Admin Write "<password>" for password field
                                    When Admin Click Login Button
                                    When Admin Click Service Type
                                    When Admin add New Service Type
                                    When Admin Write Service Information
                                    Then Admin Check All Service Type
                                    Examples:
                                    |username|password|
                                    |admin   |******  |

                                    @DashboardServiceProductGroup
                                    Scenario Outline: Correct Login & Technical Service / Service Product Group Page
                                      When Admin Write "<username>" for username field
                                      When Admin Write "<password>" for password field
                                      When Admin Click Login Button
                                      When Admin Click Product Group
                                      When Admin Add new Product Group
                                      When Admin Write Product Group Information
                                      Then Check All Product Group
                                      Examples:
                                      |username|password|
                                      |admin   |******  |

                                      # HATALI : Servis Kaydi olusturuldugunda Personel ve Araç Ekleme kisminin olmasi gerek
                                      #          fakat (ARAC EKLEME) sayfasi yapilmamis veya eksik arac tanimlanmiyor
                                      #          bu yüzden servis kaydi olusturulsa da Servis Tanimlanamiyor
                                      @DashboardServiceRecords
                                      Scenario Outline: Correct Login & Technical Service / Service Records Page
                                        When Admin Write "<username>" for username field
                                        When Admin Write "<password>" for password field
                                        When Admin Click Login Button
                                        When Admin Click Services Records
                                        When Admin Add New Services Records
                                        When Admin Write Services Records Information
                                        Then Check All Services Records
                                        Examples:
                                        |username|password|
                                        |admin   |******  |


                                        @DashboardStopFinishReason
                                        Scenario Outline: Correct Login & Technical Service / Service Stop-Finish Reason Page
                                          When Admin Write "<username>" for username field
                                          When Admin Write "<password>" for password field
                                          When Admin Click Login Button
                                          When Admin Click Stop-Finish Reason Page
                                          When Admin add New Reason
                                          When Admin Write Reason Information
                                          Then Admin Check Reasons
                                          Examples:
                                          |username|password|
                                          |admin   |******  |

                                          # HATA : Dinamik kayitlar olusturunca "Basariyla Eklendi" diye
                                          #        Alert cikiyor fakat eklenen kayitlar görüntülenemiyor
                                          @DashboardDynamicRecords
                                          Scenario Outline: Correct Login & Technical Service / Dynamic Records Page
                                            When Admin Write "<username>" for username field
                                            When Admin Write "<password>" for password field
                                            When Admin Click Login Button
                                            When Admin Click Dynamic Records
                                            When Admin Add new Dynamic Records
                                            When Admin Write Dynamic Records Information
                                            Then Admin Check All Dynamic Records
                                            Examples:
                                            |username|password|
                                            |admin   |******  |


                                            @DashboardProductionPage
                                            Scenario Outline: Correct Login & Production Page / Feature Definitions
                                              When Admin Write "<username>" for username field
                                              When Admin Write "<password>" for password field
                                              When Admin Click Login Button
                                              When Admin Click Production Page
                                              When Admin Click Feature Definition Page
                                              When Admin Write New Information
                                              Then Check All Feature Definitions
                                              Examples:
                                              |username|password|
                                              |admin   |******  |

                                              # input kismini Mustafa Beye sor.
                                              @DashboardPersonelSelectPage
                                              Scenario Outline: Correct Login & Production Page / Personal Select Reason
                                                When Admin Write "<username>" for username field
                                                When Admin Write "<password>" for password field
                                                When Admin Click Login Button
                                                When Admin Click Production Page
                                                When Admin Click New Personel
                                                When Admin Write New Personel Information
                                                Then Admin Check All Personel Select Reason
                                                Examples:
                                                  |username|password|
                                                  |admin   |******  |

                                                # input kismini Mustafa Beye sor.
                                                @DashboardJobRotation
                                                Scenario Outline: Correct Login & Production Page / Job Rotation Page
                                                  When Admin Write "<username>" for username field
                                                  When Admin Write "<password>" for password field
                                                  When Admin Click Login Button
                                                  When Admin Click Production Page
                                                  When Admin Click Job Rotation Page
                                                  When Admin Click Job Type Definition
                                                  When Admin Write Job Rotation Type Information
                                                  Then Check All Job Rotation
                                                  Examples:
                                                    |username|password|
                                                    |admin   |******  |

                                                  @DashboardFinancePage
                                                  Scenario Outline: Correct Login & Finance Page / Finance Page
                                                    When Admin Write "<username>" for username field
                                                    When Admin Write "<password>" for password field
                                                    When Admin Click Login Button
                                                    When Admin Click Finance Page
                                                    When Admin Click Collection Page
                                                    When Admin Write Collection Informatin
                                                    Then Admin Check All Collection List
                                                    Examples:
                                                      |username|password|
                                                      |admin   |******  |


                                                      @DashboardFinanceListPage
                                                      Scenario Outline: Correct Login & Finance Page / Approval Reject Collection List Page
                                                        When Admin Write "<username>" for username field
                                                        When Admin Write "<password>" for password field
                                                        When Admin Click Login Button
                                                        When Admin Click Finance Page
                                                        When Admin Click Collection Page
                                                        When Admin Click Collection Approval Reject Page
                                                        When Admin Selected Collection Approval or Reject
                                                        Then Admin Check All Collection
                                                        Examples:
                                                          |username|password|
                                                          |admin   |******  |

                                                        #29/07/2025
                                                        @DashboardInsurancePage
                                                        Scenario Outline: Correct Login & Finance Page / Insurance Page / Immovables Page add Immovables
                                                          When Admin Write "<username>" for username field
                                                          When Admin Write "<password>" for password field
                                                          When Admin Click Login Button
                                                          When Admin Click Finance Page
                                                          When Admin Click Insurance Page
                                                          When Admin Click Immovables List
                                                          When Admin Add new Immovables List
                                                          Then Check Immovable List
                                                          Examples:
                                                          |username|password|
                                                          |admin   |******  |

                                                          @DashboardInsuranceVehicleList
                                                          Scenario Outline: Correct Login & Finance Page / Insurance Page / Vehicle Page add Vehicle
                                                            When Admin Write "<username>" for username field
                                                            When Admin Write "<password>" for password field
                                                            When Admin Click Login Button
                                                            When Admin Click Finance Page
                                                            When Admin Click Insurance Page
                                                            When Admin Click Vehicle List Page
                                                            When Admin add New Vehicle
                                                            Then Check Vehicle List
                                                            Examples:
                                                            |username|password|
                                                            |admin   |******  |

                                                            # HATA : Tablodaki (Adres) kismina girilen veriler gorunmuyor
                                                            #        sadece düzenle dedikten sonra adres eklenirse gorunuyor
                                                            #        ve adress kismi girilse de bos donuyor
                                                            @DashboardInsurancePersonListPage
                                                            Scenario Outline: Correct Login & Finance Page / Insurance Page / Person Insurance Page add Person Insurance
                                                              When Admin Write "<username>" for username field
                                                              When Admin Write "<password>" for password field
                                                              When Admin Click Login Button
                                                              When Admin Click Finance Page
                                                              When Admin Click Insurance Page
                                                              When Admin Click Person List Page
                                                              When Admin add New Person Insurance
                                                              Then Check Insurance Person List
                                                              Examples:
                                                              |username|password|
                                                              |admin   |******  |

                                                              @DashboardInsuranceCompaniesPage
                                                              Scenario Outline: Correct Login & Finance Page / Insurance Page / Insurance Companies
                                                                When Admin Write "<username>" for username field
                                                                When Admin Write "<password>" for password field
                                                                When Admin Click Login Button
                                                                When Admin Click Finance Page
                                                                When Admin Click Insurance Page
                                                                When Admin Click Insurance Companies Page
                                                                When Admin add New Insurance Companies
                                                                Then Check all Insurance Companies
                                                                Examples:
                                                                |username|password|
                                                                |admin   |******  |

                                                                @DashboardPolicyListPage
                                                                Scenario Outline: Correct Login & Finance Page / Insurance Page / Policy List Page
                                                                  When Admin Write "<username>" for username field
                                                                  When Admin Write "<password>" for password field
                                                                  When Admin Click Login Button
                                                                  When Admin Click Finance Page
                                                                  When Admin Click Insurance Page
                                                                  When Admin Click Policy List Page
                                                                  When Admin add New Policy
                                                                  When Admin Write Policy Information
                                                                  Then Check all Policy
                                                                  Examples:
                                                                  |username|password|
                                                                  |admin   |******  |

                                                                  @DashboardNewInsuranceEntry
                                                                  Scenario Outline: Correct Login & Finance Page / Insurance Page / New Insurance Entry
                                                                    When Admin Write "<username>" for username field
                                                                    When Admin Write "<password>" for password field
                                                                    When Admin Click Login Button
                                                                    When Admin Click Finance Page
                                                                    When Admin Click Insurance Page
                                                                    When Admin Click New Insurance Entry
                                                                    When Admin add Person Insurance
                                                                    Then Check all People Insurance
                                                                    Examples:
                                                                    |username|password|
                                                                    |admin   |******  |

                                                                    # HATA : Rapor Hazirlama Sayfasinda Tablo isimlerini bos gönderip
                                                                    # (RAPOR OLUSTUR) butonuna basınca buton calismiyor ve kayboluyor
                                                                    @DashboardDynamicReports
                                                                    Scenario Outline: Correct Login & Dynamic Reports Page
                                                                      When Admin Write "<username>" for username field
                                                                      When Admin Write "<password>" for password field
                                                                      When Admin Click Login Button
                                                                      When Admin Click Dynamic Reports
                                                                      When Admin add New Report
                                                                      Then Admin Prepare a Report Page Button Click Fault
                                                                      Examples:
                                                                        |username|password|
                                                                        |admin   |******  |

                                                                      @DashboardNewExportPage
                                                                      Scenario Outline: Correct Login & Export Page
                                                                        When Admin Write "<username>" for username field
                                                                        When Admin Write "<password>" for password field
                                                                        When Admin Click Login Button
                                                                        When Admin Click Export Page
                                                                        When Admin Click Offer Page
                                                                        When Admin Create New Export Offer
                                                                        When Admin Write Information Export Offer
                                                                        Then Send for Approval
                                                                        Examples:
                                                                         |username|password|
                                                                         |admin   |******  |

                                                                        # Cari secemedin buraya bak
                                                                        @DashboardExportFileOperationPage
                                                                        Scenario Outline: Correct Login & Export File Operation Page
                                                                          When Admin Write "<username>" for username field
                                                                          When Admin Write "<password>" for password field
                                                                          When Admin Click Login Button
                                                                          When Admin Click Export Page
                                                                          When Admin Click Export File Operation Page
                                                                          When Admin Click New File
                                                                          When Admin Write New File Information
                                                                          Then Check All Export Files
                                                                          Examples:
                                                                          |username|password|
                                                                          |admin   |******  |

                                                                          @DashboardWorkOrderPage
                                                                          Scenario Outline: Correct Login & Work Order Page / Receipt Page
                                                                            When Admin Write "<username>" for username field
                                                                            When Admin Write "<password>" for password field
                                                                            When Admin Click Login Button
                                                                            When Admin Click Work Order Page
                                                                            When Admin Click Receipt Page
                                                                            When Admin add New Receipt
                                                                            Then Check All Receipt
                                                                            Examples:
                                                                            |username|password|
                                                                            |admin   |******  |

                                                                            @DashboardShutterReceiptPage
                                                                            Scenario Outline: Correct Login & Work Order Page / Shutter Receipt Page
                                                                              When Admin Write "<username>" for username field
                                                                              When Admin Write "<password>" for password field
                                                                              When Admin Click Login Button
                                                                              When Admin Click Work Order Page
                                                                              When Admin Shutter Receipt Page
                                                                              When Write Shutter Receipt Information
                                                                              Then Check All Shutter Receipt
                                                                              Examples:
                                                                              |username|password|
                                                                              |admin   |******  |

                                                                              #31.07.2025
                                                                              @DashboardWorkOrderListPage
                                                                              Scenario Outline: Correct Login & Work Order Page / Work Order List Page for EXCEL
                                                                                When Admin Write "<username>" for username field
                                                                                When Admin Write "<password>" for password field
                                                                                When Admin Click Login Button
                                                                                When Admin Click Work Order Page
                                                                                When Admin Click Work Order List Page
                                                                                When Admin add New Excel Work Order
                                                                                When Admin Write Excel Work Order Information
                                                                                Then Check All Excel Work Order
                                                                                Examples:
                                                                                |username|password|
                                                                                |admin   |******  |

                                                                                @DashboardManuelWorkOrderListPage
                                                                                Scenario Outline: Correct Login & Work Order Page / Work Order List For Manuel
                                                                                  When Admin Write "<username>" for username field
                                                                                  When Admin Write "<password>" for password field
                                                                                  When Admin Click Login Button
                                                                                  When Admin Click Work Order Page
                                                                                  When Admin Click Manuel Work Order
                                                                                  When Admin Write Manuel Work Order Information
                                                                                  Then Admin Check Manuel Work Order List
                                                                                  Examples:
                                                                                  |username|password|
                                                                                  |admin   |******  |


                                                                                  # HATA : fotograf secmeden Kaydet Butonuna basinca "Basarili Şekilde Kaydedildi" diyor
                                                                                  #        fakat fotograf secmedigimiz icin degisiklik olmuyor
                                                                                  @ChangeProfilePhotoPage
                                                                                  Scenario Outline: Correct Login & Change Profile Page / Change Profile Photo
                                                                                    When Admin Write "<username>" for username field
                                                                                    When Admin Write "<password>" for password field
                                                                                    When Admin Click Login Button
                                                                                    When Admin Click Profil Photo
                                                                                    When Admin Change Profil Photo
                                                                                    Then Check Successful for Change Photo
                                                                                    Examples:
                                                                                      |username|password|
                                                                                      |admin   |******  |


                                                                                    @UserLoginLogoutRecordsLogs
                                                                                    Scenario Outline: Correct Login & Reports Page / User Login Logout Records Page
                                                                                      When Admin Write "<username>" for username field
                                                                                      When Admin Write "<password>" for password field
                                                                                      When Admin Click Login Button
                                                                                      When Admin Click Reports Page
                                                                                      When Admin Click User Login Logout Records Logs
                                                                                      Then Write to PDF or EXCEL All Logs
                                                                                      Examples:
                                                                                      |username|password|
                                                                                      |admin   |******  |

                                                                                      # HATA : Sayfanin ustunde fazladan bir (KAYDET) butonu bulunmakta
                                                                                      #        kisacasi bir sayfada iki tane (KAYDET) butonu var
                                                                                      @DashboardDefinitionsPage
                                                                                      Scenario Outline: Correct Login & Definitions Page / Fixed Parameters Page
                                                                                        When Admin Write "<username>" for username field
                                                                                        When Admin Write "<password>" for password field
                                                                                        When Admin Click Login Button
                                                                                        When Admin Click Definitions Page
                                                                                        When Admin Click Fixed Parameters Page
                                                                                        Then Check the Two Saved Button
                                                                                        Examples:
                                                                                        |username|password|
                                                                                        |admin   |******  |










