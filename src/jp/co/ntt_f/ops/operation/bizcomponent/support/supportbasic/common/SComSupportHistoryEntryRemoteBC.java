package jp.co.ntt_f.ops.operation.bizcomponent.support.supportbasic.common;

//CWK2-0083PT2 削除開始
//import java.sql.SQLException;
//import java.util.ArrayList;
//CWK2-0083PT2 削除終了

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0083PT2 削除
//import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0083PT2 削除
//import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComItemNameSetDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SComSupportHistoryEntryBC;
//CWK2-0083PT2 削除開始
//import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
//CWK2-0083PT2 削除終了

import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応履歴登録機能呼び出しクラスです。</p>
 * <p>[詳 細] 画面より呼び出される対応基本登録機能呼び出し機能です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/31 CWK2-0083PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 内海 淳 初版
 * @author 2006/05/31 内海 淳 CWK2-0083PT2 対応
 */
public class SComSupportHistoryEntryRemoteBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportHistoryEntryRemoteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応履歴登録機能呼び出しクラス";

    /**
     * DBでNullをせってい。
     */
    public static final int DB_INT_NULL = -1;

    /**
     * DBでNullをせってい。
     */
    public static final String DB_STRING_NULL = "";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportHistoryEntryRemoteBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportHistoryEntryRemoteBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本登録呼び出し(RMI履歴登録・変更)START");
        }
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

        //CWK2-0083PT2 削除開始
        //// データコネクション
        //DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);
        //
        //// 項目編集処理
        //// 履歴ID、名称取得修正
        //getMasterName(conn, reqBo);
        //CWK2-0083PT2 削除終了

        // 対応基本登録API呼び出し
        componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
        SComSupportHistoryEntryBC sComSupportBC = new SComSupportHistoryEntryBC(componentContext);
        sComSupportBC.action();

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本登録呼び出し(RMI履歴登録・変更)END");
        }
    }

    //CWK2-0083PT2 削除開始
    ///**
    // * <p>[概 要] 最新和名情報取得処理。</p>
    // * <p>[詳 細] 最新の和名、履歴IDの取得を行い 更新情報に設定する。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param reqBo 対応基本ビジネスオブジェクト
    // * @throws BusinessComponentException コンポーネント実行例外
    // * @throws EscapeBusinessComponentException コンポーネント実行例外
    // */
    //private void getMasterName(DBConnection conn, SComSupportBasicEntryBO reqBo)
    //        throws BusinessComponentException, EscapeBusinessComponentException {
    //
    //    // 名称取得用DAO
    //    SComItemNameSetDAO nameDao;
    //    // IDに紐づく名称を取得します。
    //    nameDao = new SComItemNameSetDAO();
    //    SComSupportBasicEntryBO nmBo = null;
    //
    //    try {
    //        nmBo = (SComSupportBasicEntryBO)((ArrayList)nameDao.select(conn, reqBo)).get(0);
    //        // パラメータ未設定項目について、ＤＢから取得した値で設定します。
    //
    //        // エリア区分履歴ID
    //        if (reqBo.getSitenCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getSitenCd() != DB_INT_NULL) {
    //                if (nmBo.getSitenRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setSitenRid(nmBo.getSitenRid());
    //                } else {
    //                    reqBo.setSitenRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setSitenRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setSitenRid(NullValueConstants.LONG_NULL);
    //        }
    //        // 県域履歴ID
    //        if (reqBo.getEigyoCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getEigyoCd() != DB_INT_NULL) {
    //                if (nmBo.getEigyoRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setEigyoRid(nmBo.getEigyoRid());
    //                } else {
    //                    reqBo.setEigyoRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setEigyoRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setEigyoRid(NullValueConstants.LONG_NULL);
    //        }
    //        // サービスセンタ履歴ID
    //        if (reqBo.getScCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getScCd() != DB_INT_NULL) {
    //                if (nmBo.getScRid() != NullValueConstants.LONG_NULL) {
    //                    reqBo.setScRid(nmBo.getScRid());
    //                } else {
    //                    reqBo.setScRid(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setScRid(DB_INT_NULL);
    //            }
    //        } else {
    //            reqBo.setScRid(NullValueConstants.LONG_NULL);
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // ビル情報の検索は 業拡対象外 以外の場合
    //            // ビル履歴ID、ビル名称、資産管理会社履歴ID（ビル）
    //            if (reqBo.getBillId() != null) {
    //                if (reqBo.getBillId().length() != 0) {
    //                    if (nmBo.getBillNm() != null) {
    //                        reqBo.setBillNm(nmBo.getBillNm());
    //                    } else {
    //                        reqBo.setBillNm(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getBillRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setBillRid(nmBo.getBillRid());
    //                    } else {
    //                        reqBo.setBillRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnkaiBkRid(nmBo.getSisnkaiBkRid());
    //                    } else {
    //                        reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTokuteiOnFlg() != NullValueConstants.INT_NULL) {
    //                        reqBo.setTokuteiOnFlg(nmBo.getTokuteiOnFlg());
    //                    } else {
    //                        reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                    }
    //                } else {
    //                    reqBo.setBillNm(DB_STRING_NULL);
    //                    reqBo.setBillRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                }
    //            } else {
    //                if (reqBo.getBillNm() != null) {
    //                    reqBo.setBillId(DB_STRING_NULL);
    //                    reqBo.setBillRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiBkRid(DB_INT_NULL);
    //                    reqBo.setTokuteiOnFlg(DB_INT_NULL);
    //                } else {
    //                    reqBo.setBillRid(NullValueConstants.LONG_NULL);
    //                    reqBo.setSisnkaiBkRid(NullValueConstants.LONG_NULL);
    //                    reqBo.setTokuteiOnFlg(NullValueConstants.INT_NULL);
    //                }
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
    //                && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
    //            // 監視設備情報の検索は 業拡対象外 以外の場合
    //            // 監視装置履歴ID、対応装置名称、監視装置名称、号器、フロアCD、フロア名称
    //            if (reqBo.getSotiId() != null) {
    //                // 監視装置履歴ＩＤ
    //                if (reqBo.getSotiId().length() != 0) {
    //                    if (nmBo.getKsouchiRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setKsouchiRid(nmBo.getKsouchiRid());
    //                    } else {
    //                        reqBo.setKsouchiRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTaiouSotNm() != null) {
    //                        reqBo.setTaiouSotNm(nmBo.getTaiouSotNm());
    //                    } else {
    //                        reqBo.setTaiouSotNm(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getSotNm2() != null) {
    //                        reqBo.setSotNm2(nmBo.getSotNm2());
    //                    } else {
    //                        reqBo.setSotNm2(DB_STRING_NULL);
    //                    }
    //                    if (nmBo.getGoki() != NullValueConstants.INT_NULL) {
    //                        reqBo.setGoki(nmBo.getGoki());
    //                    } else {
    //                        reqBo.setGoki(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getTaiouSotiSbtCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setTaiouSotiSbtCd(nmBo.getTaiouSotiSbtCd());
    //                    } else {
    //                        reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getUnitSu() != NullValueConstants.INT_NULL) {
    //                        reqBo.setUnitSu(nmBo.getUnitSu());
    //                    } else {
    //                        reqBo.setUnitSu(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjghbCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setSisnjghbCd(nmBo.getSisnjghbCd());
    //                    } else {
    //                        reqBo.setSisnjghbCd(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjgbuCd() != NullValueConstants.INT_NULL) {
    //                        reqBo.setSisnjgbuCd(nmBo.getSisnjgbuCd());
    //                    } else {
    //                        reqBo.setSisnjgbuCd(DB_INT_NULL);
    //                    }
    //                } else {
    //                    reqBo.setKsouchiRid(DB_INT_NULL);
    //                    reqBo.setTaiouSotiSbtCd(DB_INT_NULL);
    //                    reqBo.setUnitSu(DB_INT_NULL);
    //                    reqBo.setSisnjghbCd(DB_INT_NULL);
    //                    reqBo.setSisnjgbuCd(DB_INT_NULL);
    //                }
    //            } else {
    //                reqBo.setKsouchiRid(NullValueConstants.LONG_NULL);
    //                reqBo.setGoki(NullValueConstants.INT_NULL);
    //                reqBo.setTaiouSotiSbtCd(NullValueConstants.INT_NULL);
    //                reqBo.setUnitSu(NullValueConstants.INT_NULL);
    //                reqBo.setSisnjghbCd(NullValueConstants.INT_NULL);
    //                reqBo.setSisnjgbuCd(NullValueConstants.INT_NULL);
    //            }
    //        } else {
    //            // 監視対象外の場合は 対応装置種別「未設定」固定。
    //            reqBo.setTaiouSotiSbtCd(TaiouSotiSbtCdConstants.YET);
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF
    //                && reqBo.getJohokbnCd() != JohoKbnCdConstants.BL_MONITOR_OFF) {
    //            // フロア情報の検索は 業拡対象外 以外の場合
    //            // フロアCD
    //            if (reqBo.getFloorCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getFloorCd() != DB_INT_NULL) {
    //                    if (nmBo.getFloorNm() != null) {
    //                        reqBo.setFloorNm(nmBo.getFloorNm());
    //                    } else {
    //                        reqBo.setFloorNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setFloorNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                reqBo.setFloorNm(DB_STRING_NULL);
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // 資産管理会社情報の検索は 業拡対象外 以外の場合
    //            // 資産管理会社履歴ID、資産管理会社名称
    //            if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getSisnkaiSoCd() != DB_INT_NULL) {
    //                    if (nmBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnkaiSoRid(nmBo.getSisnkaiSoRid());
    //                    } else {
    //                        reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnkaiTaNm() != null) {
    //                        reqBo.setSisnkaiTaNm(nmBo.getSisnkaiTaNm());
    //                    } else {
    //                        reqBo.setSisnkaiTaNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                    reqBo.setSisnkaiTaNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                if (reqBo.getSisnkaiTaNm() != null) {
    //                    reqBo.setSisnkaiSoCd(DB_INT_NULL);
    //                    reqBo.setSisnkaiSoRid(DB_INT_NULL);
    //                } else {
    //                    reqBo.setSisnkaiSoRid(NullValueConstants.LONG_NULL);
    //                }
    //            }
    //        }
    //        if (reqBo.getJohokbnCd() != JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
    //            // 資産管理事業所情報の検索は 業拡対象外 以外の場合
    //            // 資産管理事業所履歴ID、資産管理事業所名称
    //            if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
    //                if (reqBo.getSisnjgshCd() != DB_INT_NULL) {
    //                    if (nmBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
    //                        reqBo.setSisnjgshRid(nmBo.getSisnjgshRid());
    //                    } else {
    //                        reqBo.setSisnjgshRid(DB_INT_NULL);
    //                    }
    //                    if (nmBo.getSisnjgshNm() != null) {
    //                        reqBo.setSisnjgshNm(nmBo.getSisnjgshNm());
    //                    } else {
    //                        reqBo.setSisnjgshNm(DB_STRING_NULL);
    //                    }
    //                } else {
    //                    reqBo.setSisnjgshRid(DB_INT_NULL);
    //                    reqBo.setSisnjgshNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                if (reqBo.getSisnjgshNm() != null) {
    //                    reqBo.setSisnjgshCd(DB_INT_NULL);
    //                    reqBo.setSisnjgshRid(DB_INT_NULL);
    //                } else {
    //                    reqBo.setSisnjgshRid(NullValueConstants.LONG_NULL);
    //                }
    //            }
    //        }
    //        // 警報内容名称
    //        if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
    //            if (reqBo.getKeihouCd() != DB_INT_NULL) {
    //                if (nmBo.getKeihouNm() != null) {
    //                    reqBo.setKeihouNm(nmBo.getKeihouNm());
    //                } else {
    //                    reqBo.setKeihouNm(DB_STRING_NULL);
    //                }
    //            } else {
    //                reqBo.setKeihouNm(DB_STRING_NULL);
    //            }
    //        } else {
    //            // 警報内容名称に設定されている値を有効にする。
    //        }
    //
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【正常終了】");
    //        }
    //    } catch (SQLException e) {
    //        // SQL例外
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【失敗】");
    //        }
    //    } catch (Exception e) {
    //        // 例外
    //        if (MHH.isDebug()) {
    //            MHH.debug("##名称取得処理【失敗】");
    //        }
    //    }
    //}
    //CWK2-0083PT2 削除終了

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SComSupportHistoryEntryRemoteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
