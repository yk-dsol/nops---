package jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenu;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuItemCreation;
import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
// CWK2-0035PT3 追加開始
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlist.BilSttnListCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.gensttn.bilsttnlistfilter.BilSttnListFilterCL;
// CWK2-0035PT3 追加終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP;

/**
 * <p>[概 要] 連絡先一覧メニューアイテムクリエイターです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/06 CWK2-0290PT2 対応。
 *            2006/09/15 CWK2-0035PT3 対応。
 *            2007/02/28 CWK2-0063S後 対応。
 *            2007/03/05 v2_2-18      変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/07/13 西村 正英 CWK2-0290PT2 対応
 * @author 2006/09/15 梶村 健太 CWK2-0035PT3 対応
 * @author 2006/02/28 上間 祐芳 CWK2-0063S後 対応
 * @author 2007/03/05 松島 寿   v2_2-18 変更
 */
public class ContactListFilterPopupMenuItemCreator implements IFilterMenuItemCreation {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListFilterPopupMenuItemCreator.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対象オブジェクトです。
     */
    private IContactListFilterMenuTarget target;

    // CWK2-0290PT2 追加開始
    /**
     * 親フレームです。
     */
    private AbstractFrame parentFrame;
    // CWK2-0290PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] このコンストラクタは、全業務の画面起動防止処理終了後に必ず削除して下さい。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/07/13 CWK2-0290PT2 対応により削除。</p>
     */
//    public ContactListFilterPopupMenuItemCreator() {
//    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/07/06 CWK2-0290PT2 対応により追加。</p>
     * @param newParentFrame 親フレーム
     */
    public ContactListFilterPopupMenuItemCreator(AbstractFrame newParentFrame) {

        this.parentFrame = newParentFrame;
    }

    /**
     * <p>[概 要] メニュー表示対象を判定しその判定に応じたメニューアイテムを返します。</p>
     * <p>[詳 細] アイテム追加させないとき(フィルタ対象のとき)は null を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTarget 対象のオブジェクト
     * @return 汎用メニューアイテム
     */
    public JMenuItem createMenuItem(IFilterMenuTarget newTarget) {

        if (newTarget instanceof IContactListFilterMenuTarget) {
            // 連絡・配信アイテム表示対象の場合です。

            this.target = (IContactListFilterMenuTarget) newTarget;

            // ポップアップメニュー内に表示するアイテムのリストです。
            ArrayList items = new ArrayList(9);

            // お客様連絡メニューの作成をします。
            if (target.canVisibleCustomerBill() || target.canVisibleCustomerEquip()) {
                BaseMenu custMenu = new BaseMenu("お客様連絡");
                // お客様連絡（ビル）メニューを作成をします。
                if (target.canVisibleCustomerBill()) {
                    BaseMenuItem item = new BaseMenuItem("ビル");

                    if (target.getCustomerBillCP() instanceof CustContactListOfBillCP) {
                        item.addActionListener(new ActionListener() {

                            public void actionPerformed(ActionEvent e) {

                                SwingUtilities.invokeLater(new Runnable() {

                                    public void run() {

                                        // CWK2-0290PT2 修正開始
//                                        CustContactListOfBillCL frame = new CustContactListOfBillCL();
//                                        frame.receiveParameter(target.getCustomerBillCP());
//                                        frame.show();
//                                        frame.toFront();
                                        CustContactListOfBillCL frame = null;
                                        try {
                                            frame = (CustContactListOfBillCL)FrameFactory.createOrShow(
                                                    parentFrame,
                                                    CustContactListOfBillCL.class,
                                                    (CustContactListOfBillCP)target.getCustomerBillCP());
                                            frame.setVisible(true);
                                            frame.receiveParameter(target.getCustomerBillCP());
                                        } catch (AlreadyCreatedException e1) {
                                            // 他で既に開かれている。
                                            return;
                                        } catch (TransitionException e1) {
                                            // ログ出力、ダイアログ表示は共通部品で実施。
                                            return;
                                        }
                                        // CWK2-0290PT2 修正終了
                                    }
                                });
                            }
                        });

                    } else if (target.getCustomerBillCP() instanceof ContactListCP) {
                        item.addActionListener(new ActionListener() {

                            public void actionPerformed(ActionEvent e) {

                                SwingUtilities.invokeLater(new Runnable() {

                                    public void run() {

                                        // CWK2-0290PT2 修正開始
//                                        ContactListCL frame = new ContactListCL();
//                                        frame.receiveParameter(target.getCustomerBillCP());
//                                        frame.show();
//                                        frame.toFront();
                                        ContactListCL frame = null;
                                        try {
                                            // CWK2-0035PT3 修正開始
                                            ContactListCP contactListCP = ((ContactListCP)target.getCustomerBillCP());
                                            // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                            if ("A021000".equals(parentFrame.getFunctionId())
                                                    || "A021100".equals(parentFrame.getFunctionId())) {

                                                if (parentFrame instanceof BilSttnListCL) {

                                                    // ビル状況一覧画面クラスにキャスト
                                                    BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                                    // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                    contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                                } else if (parentFrame instanceof BilSttnListFilterCL) {

                                                    // ビル状況一覧（フィルタ）画面クラスにキャスト
                                                    BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                                    // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                    contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                                }
                                            }

                                            //frame = (ContactListCL)FrameFactory.createOrShow(
                                            //        parentFrame,
                                            //        ContactListCL.class,
                                            //        (ContactListCP)target.getCustomerBillCP());
                                            //frame.setVisible(true);
                                            //frame.receiveParameter(target.getCustomerBillCP());

                                            frame = (ContactListCL)FrameFactory.createOrShow(
                                                    parentFrame,
                                                    ContactListCL.class,
                                                    contactListCP);
                                            frame.setVisible(true);
                                            frame.receiveParameter(contactListCP);
                                            // CWK2-0035PT3 修正終了
                                        } catch (AlreadyCreatedException e1) {
                                            // 他で既に開かれている。
                                            return;
                                        } catch (TransitionException e1) {
                                            // ログ出力、ダイアログ表示は共通部品で実施。
                                            return;
                                        }
                                        // CWK2-0290PT2 修正終了
                                    }
                                });
                            }
                        });
                    }
                    custMenu.add(item);
                }

                // お客様連絡（設備）メニューを作成します。
                if (target.canVisibleCustomerEquip()) {
                    BaseMenuItem item = new BaseMenuItem("設備");

                    if (target.getCustomerEquipCP() instanceof CustContactListOfEquipCP) {
                        item.addActionListener(new ActionListener() {

                            public void actionPerformed(ActionEvent e) {

                                SwingUtilities.invokeLater(new Runnable() {

                                    public void run() {

                                        // CWK2-0290PT2 修正開始
//                                        CustContactListOfEquipCL frame = new CustContactListOfEquipCL();
//                                        frame.receiveParameter(target.getCustomerEquipCP());
//                                        frame.show();
//                                        frame.toFront();
                                        CustContactListOfEquipCL frame = null;
                                        try {
                                            frame = (CustContactListOfEquipCL)FrameFactory.createOrShow(
                                                    parentFrame,
                                                    CustContactListOfEquipCL.class,
                                                    (CustContactListOfEquipCP)target.getCustomerEquipCP());
                                            frame.setVisible(true);
                                            frame.receiveParameter(target.getCustomerEquipCP());
                                        } catch (AlreadyCreatedException e1) {
                                            // 他で既に開かれている。
                                            return;
                                        } catch (TransitionException e1) {
                                            // ログ出力、ダイアログ表示は共通部品で実施。
                                            return;
                                        }
                                        // CWK2-0290PT2 修正終了
                                    }
                                });
                            }
                        });

                    } else if (target.getCustomerBillCP() instanceof ContactListCP) {
                        item.addActionListener(new ActionListener() {

                            public void actionPerformed(ActionEvent e) {

                                SwingUtilities.invokeLater(new Runnable() {

                                    public void run() {

                                        // CWK2-0290PT2 修正開始
//                                        ContactListCL frame = new ContactListCL();
//                                        frame.receiveParameter(target.getCustomerEquipCP());
//                                        frame.show();
//                                        frame.toFront();
                                        ContactListCL frame = null;
                                        try {
                                            frame = (ContactListCL)FrameFactory.createOrShow(
                                                    parentFrame,
                                                    ContactListCL.class,
                                                    (ContactListCP)target.getCustomerEquipCP());
                                            frame.setVisible(true);
                                            frame.receiveParameter(target.getCustomerEquipCP());
                                        } catch (AlreadyCreatedException e1) {
                                            // 他で既に開かれている。
                                            return;
                                        } catch (TransitionException e1) {
                                            // ログ出力、ダイアログ表示は共通部品で実施。
                                            return;
                                        }
                                        // CWK2-0290PT2 修正終了
                                    }
                                });
                            }
                        });
                    }
                    custMenu.add(item);
                }
                //CWK2-0063S後 修正開始
//                items.add(custMenu);
                //custMenuに登録されたitemが1個のときは最下位層であるitemをitemsに設定
                //custMenu(BaseMenuクラス)とitem(BaseMenuItemクラス)はJMenuItemを継承元してるため等価に扱われる。
                if (custMenu.getItemCount() > 1) {
                    items.add(custMenu);
                } else {
                    BaseMenuItem item = (BaseMenuItem)custMenu.getItem(0);
                    item.setText("お客様連絡");
                    items.add(item);
                }
                //CWK2-0063S後 修正終了
            }

            // NTT－F／FE連絡メニューを作成します。
            if (target.canVisibleNttFFe()) {
                // v2_2-18 変更行
                //BaseMenuItem item = new BaseMenuItem("Ｆ／ＦＥ連絡");
                BaseMenuItem item = new BaseMenuItem("社内連絡");

                if (target.getNttFFeCP() instanceof NTTFFEContactListCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    NTTFFEContactListCL frame = new NTTFFEContactListCL();
//                                    frame.receiveParameter(target.getNttFFeCP());
//                                    frame.show();
//                                    frame.toFront();
                                    NTTFFEContactListCL frame = null;
                                    try {
                                        frame = (NTTFFEContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                NTTFFEContactListCL.class,
                                                (NTTFFEContactListCP)target.getNttFFeCP());
                                        frame.setVisible(true);
                                        frame.receiveParameter(target.getNttFFeCP());
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });

                } else if (target.getCustomerBillCP() instanceof ContactListCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    ContactListCL frame = new ContactListCL();
//                                    frame.receiveParameter(target.getNttFFeCP());
//                                    frame.show();
//                                    frame.toFront();
                                    ContactListCL frame = null;
                                    try {
                                        // CWK2-0035PT3 修正開始
                                        ContactListCP contactListCP = ((ContactListCP)target.getNttFFeCP());
                                        // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                        if ("A021000".equals(parentFrame.getFunctionId())
                                                || "A021100".equals(parentFrame.getFunctionId())) {

                                            if (parentFrame instanceof BilSttnListCL) {

                                                // ビル状況一覧画面クラスにキャスト
                                                BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                                // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                            } else if (parentFrame instanceof BilSttnListFilterCL) {

                                                // ビル状況一覧（フィルタ）画面クラスにキャスト
                                                BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                                // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                            }
                                        }

                                        //frame = (ContactListCL)FrameFactory.createOrShow(
                                        //        parentFrame,
                                        //        ContactListCL.class,
                                        //        (ContactListCP)target.getNttFFeCP());
                                        //frame.setVisible(true);
                                        //frame.receiveParameter(target.getNttFFeCP());

                                        frame = (ContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                ContactListCL.class,
                                                contactListCP);
                                        frame.setVisible(true);
                                        frame.receiveParameter(contactListCP);
                                        // CWK2-0035PT3 修正終了
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });
                }
                items.add(item);
            }

            // 電力会社連絡メニューを作成します。
            if (target.canVisibleEpc()) {
                BaseMenuItem item = new BaseMenuItem("電力会社連絡");

                if (target.getEpcCP() instanceof EPCContactListInitCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    EPCContactListCL frame = new EPCContactListCL();
//                                    frame.receiveParameter(target.getEpcCP());
//                                    frame.show();
//                                    frame.toFront();
                                    EPCContactListCL frame = null;
                                    try {
                                        frame = (EPCContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                EPCContactListCL.class,
                                                (EPCContactListInitCP)target.getEpcCP());
                                        frame.setVisible(true);
                                        frame.receiveParameter(target.getEpcCP());
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });

                } else if (target.getCustomerBillCP() instanceof ContactListCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    ContactListCL frame = new ContactListCL();
//                                    frame.receiveParameter(target.getEpcCP());
//                                    frame.show();
//                                    frame.toFront();
                                    ContactListCL frame = null;
                                    try {
                                        // CWK2-0035PT3 修正開始
                                        ContactListCP contactListCP = ((ContactListCP)target.getEpcCP());
                                        // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                        if ("A021000".equals(parentFrame.getFunctionId())
                                                || "A021100".equals(parentFrame.getFunctionId())) {

                                            if (parentFrame instanceof BilSttnListCL) {

                                                // ビル状況一覧画面クラスにキャスト
                                                BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                                // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                            } else if (parentFrame instanceof BilSttnListFilterCL) {

                                                // ビル状況一覧（フィルタ）画面クラスにキャスト
                                                BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                                // PC画面出力用帳票出力イメージXMLパラメータ設定
                                                contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                            }
                                        }

                                        //frame = (ContactListCL)FrameFactory.createOrShow(
                                        //        parentFrame,
                                        //        ContactListCL.class,
                                        //        (ContactListCP)target.getEpcCP());
                                        //frame.setVisible(true);
                                        //frame.receiveParameter(target.getEpcCP());

                                        frame = (ContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                ContactListCL.class,
                                                contactListCP);
                                        frame.setVisible(true);
                                        frame.receiveParameter(contactListCP);
                                        // CWK2-0035PT3 修正終了
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });
                }
                items.add(item);
            }

            // メーカ連絡メニューを作成します。
            if (target.canVisibleMaker()) {
                BaseMenuItem item = new BaseMenuItem("メーカ連絡");

                if (target.getMakerCP() instanceof MakerContactListInitCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    MakerContactListCL frame = new MakerContactListCL();
//                                    frame.receiveParameter(target.getMakerCP());
//                                    frame.show();
//                                    frame.toFront();
                                    MakerContactListCL frame = null;
                                    try {
                                        frame = (MakerContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                MakerContactListCL.class,
                                                (MakerContactListInitCP)target.getMakerCP());
                                        frame.setVisible(true);
                                        frame.receiveParameter(target.getMakerCP());
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });

                } else if (target.getCustomerBillCP() instanceof ContactListCP) {
                    item.addActionListener(new ActionListener() {

                        public void actionPerformed(ActionEvent e) {

                            SwingUtilities.invokeLater(new Runnable() {

                                public void run() {

                                    // CWK2-0290PT2 修正開始
//                                    ContactListCL frame = new ContactListCL();
//                                    frame.receiveParameter(target.getMakerCP());
//                                    frame.show();
//                                    frame.toFront();
                                    ContactListCL frame = null;
                                    try {
                                        frame = (ContactListCL)FrameFactory.createOrShow(
                                                parentFrame,
                                                ContactListCL.class,
                                                (ContactListCP)target.getMakerCP());
                                        frame.setVisible(true);
                                        frame.receiveParameter(target.getMakerCP());
                                    } catch (AlreadyCreatedException e1) {
                                        // 他で既に開かれている。
                                        return;
                                    } catch (TransitionException e1) {
                                        // ログ出力、ダイアログ表示は共通部品で実施。
                                        return;
                                    }
                                    // CWK2-0290PT2 修正終了
                                }
                            });
                        }
                    });
                }
                items.add(item);
            }

            // 調達先メニューを作成します。
            if (target.canVisibleSupplier()) {
                BaseMenuItem item = new BaseMenuItem("調達先");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                // CWK2-0290PT2 修正開始
//                                ContactListCL frame = new ContactListCL();
//                                frame.receiveParameter(target.getSupplierCP());
//                                frame.show();
//                                frame.toFront();
                                ContactListCL frame = null;
                                try {
                                    // CWK2-0035PT3 修正開始
                                    ContactListCP contactListCP = target.getSupplierCP();
                                    // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                    if ("A021000".equals(parentFrame.getFunctionId())
                                            || "A021100".equals(parentFrame.getFunctionId())) {

                                        if (parentFrame instanceof BilSttnListCL) {

                                            // ビル状況一覧画面クラスにキャスト
                                            BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        } else if (parentFrame instanceof BilSttnListFilterCL) {

                                            // ビル状況一覧（フィルタ）画面クラスにキャスト
                                            BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        }
                                    }

                                    //frame = (ContactListCL)FrameFactory.createOrShow(
                                    //        parentFrame,
                                    //        ContactListCL.class,
                                    //        target.getSupplierCP());
                                    //frame.setVisible(true);
                                    //frame.receiveParameter(target.getSupplierCP());

                                    frame = (ContactListCL)FrameFactory.createOrShow(
                                            parentFrame,
                                            ContactListCL.class,
                                            contactListCP);
                                    frame.setVisible(true);
                                    frame.receiveParameter(contactListCP);
                                    // CWK2-0035PT3 修正終了
                                } catch (AlreadyCreatedException e1) {
                                    // 他で既に開かれている。
                                    return;
                                } catch (TransitionException e1) {
                                    // ログ出力、ダイアログ表示は共通部品で実施。
                                    return;
                                }
                                // CWK2-0290PT2 修正終了
                            }
                        });
                    }
                });
                items.add(item);
            }

            // ビルメニューを作成します。
            if (target.canVisibleBill()) {
                BaseMenuItem item = new BaseMenuItem("ビル");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                // CWK2-0290PT2 修正開始
//                                ContactListCL frame = new ContactListCL();
//                                frame.receiveParameter(target.getBillCP());
//                                frame.show();
//                                frame.toFront();
                                ContactListCL frame = null;
                                try {
                                    // CWK2-0035PT3 修正開始
                                    ContactListCP contactListCP = target.getBillCP();
                                    // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                    if ("A021000".equals(parentFrame.getFunctionId())
                                            || "A021100".equals(parentFrame.getFunctionId())) {

                                        if (parentFrame instanceof BilSttnListCL) {

                                            // ビル状況一覧画面クラスにキャスト
                                            BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        } else if (parentFrame instanceof BilSttnListFilterCL) {

                                            // ビル状況一覧（フィルタ）画面クラスにキャスト
                                            BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        }
                                    }

                                    //frame = (ContactListCL)FrameFactory.createOrShow(
                                    //        parentFrame,
                                    //        ContactListCL.class,
                                    //        target.getBillCP());
                                    //frame.setVisible(true);
                                    //frame.receiveParameter(target.getBillCP());

                                    frame = (ContactListCL)FrameFactory.createOrShow(
                                            parentFrame,
                                            ContactListCL.class,
                                            contactListCP);
                                    frame.setVisible(true);
                                    frame.receiveParameter(contactListCP);
                                    // CWK2-0035PT3 修正終了
                                } catch (AlreadyCreatedException e1) {
                                    // 他で既に開かれている。
                                    return;
                                } catch (TransitionException e1) {
                                    // ログ出力、ダイアログ表示は共通部品で実施。
                                    return;
                                }
                                // CWK2-0290PT2 修正終了
                            }
                        });
                    }
                });
                items.add(item);
            }

            // その他メニューを作成します。
            if (target.canVisibleOther()) {
                BaseMenuItem item = new BaseMenuItem("その他");
                item.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {

                        SwingUtilities.invokeLater(new Runnable() {

                            public void run() {

                                // CWK2-0290PT2 修正開始
//                                ContactListCL frame = new ContactListCL();
//                                frame.receiveParameter(target.getOtherCP());
//                                frame.show();
//                                frame.toFront();
                                ContactListCL frame = null;
                                try {
                                    // CWK2-0035PT3 修正開始
                                    ContactListCP contactListCP = target.getOtherCP();
                                    // 親フレームが「ビル状況一覧」、又は「ビル状況一覧（フィルタ）」の場合
                                    if ("A021000".equals(parentFrame.getFunctionId())
                                            || "A021100".equals(parentFrame.getFunctionId())) {

                                        if (parentFrame instanceof BilSttnListCL) {

                                            // ビル状況一覧画面クラスにキャスト
                                            BilSttnListCL cl = (BilSttnListCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        } else if (parentFrame instanceof BilSttnListFilterCL) {

                                            // ビル状況一覧（フィルタ）画面クラスにキャスト
                                            BilSttnListFilterCL cl = (BilSttnListFilterCL)parentFrame;
                                            // PC画面出力用帳票出力イメージXMLパラメータ設定
                                            contactListCP.setPcImageXml(cl.getPcImageXml(cl));
                                        }
                                    }

                                    //frame = (ContactListCL)FrameFactory.createOrShow(
                                    //        parentFrame,
                                    //        ContactListCL.class,
                                    //        target.getOtherCP());
                                    //frame.setVisible(true);
                                    //frame.receiveParameter(target.getOtherCP());

                                    frame = (ContactListCL)FrameFactory.createOrShow(
                                            parentFrame,
                                            ContactListCL.class,
                                            contactListCP);
                                    frame.setVisible(true);
                                    frame.receiveParameter(contactListCP);
                                    // CWK2-0035PT3 修正終了
                                } catch (AlreadyCreatedException e1) {
                                    // 他で既に開かれている。
                                    return;
                                } catch (TransitionException e1) {
                                    // ログ出力、ダイアログ表示は共通部品で実施。
                                    return;
                                }
                                // CWK2-0290PT2 修正終了
                            }
                        });
                    }
                });
                items.add(item);
            }

            int size = items.size();
            if (size == 0) {
                return null;
            } else if (size == 1) {
                BaseMenuItem item = (BaseMenuItem) items.get(0);
                item.setText("連絡・配信");
                return item;
            } else {

                BaseMenu menu = new BaseMenu("連絡・配信");
                for (int i = 0; i < size; i++) {
                    menu.add((JMenuItem) items.get(i));
                }
                return menu;
            }
        }
        return null;
    }
}

/*
 * $Log: ContactListFilterPopupMenuItemCreator.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
