package com.hotel.app.presentation.restaurant

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.hotel.app.R
import com.hotel.app.data.model.FoodCategory
import com.hotel.app.data.model.MenuItem

class RestaurantFragment : Fragment() {

    private lateinit var menuAdapter: MenuAdapter

    private val allDishes = buildMockMenu()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_restaurant, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView(view)
        setupTabs(view)
        setupDeliveryButton(view)
    }

    private fun setupRecyclerView(view: View) {
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewMenu)

        menuAdapter = MenuAdapter(allDishes) { selectedDish ->
            Toast.makeText(
                requireContext(),
                "✅ «${selectedDish.name}» добавлено в заказ!",
                Toast.LENGTH_SHORT
            ).show()

            // TODO: здесь будет переход к экрану оплаты
            // val service = HotelService(selectedDish.id, selectedDish.name,
            //     selectedDish.description, selectedDish.price, "RESTAURANT")
            // val bundle = Bundle().apply { putParcelable("hotelService", service) }
            // findNavController().navigate(R.id.paymentFragment, bundle)
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = menuAdapter
        }
    }

    private fun setupTabs(view: View) {
        val tabLayout = view.findViewById<TabLayout>(R.id.tabLayout)

        FoodCategory.values().forEach { category ->
            tabLayout.addTab(tabLayout.newTab().setText(category.displayName))
        }

        showCategory(FoodCategory.values()[0])

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val category = FoodCategory.values()[tab?.position ?: 0]
                showCategory(category)
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun showCategory(category: FoodCategory) {
        val filtered = allDishes.filter { it.category == category }
        menuAdapter.updateItems(filtered)
    }

    private fun setupDeliveryButton(view: View) {
        view.findViewById<Button>(R.id.btnDelivery).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://eda.yandex.ru"))
            startActivity(intent)
        }
    }

    private fun buildMockMenu(): List<MenuItem> = listOf(
        // Завтраки
        MenuItem(1,  "Каша овсяная",        "С мёдом и ягодами",              350,  FoodCategory.BREAKFAST,   250),
        MenuItem(2,  "Омлет с сыром",        "Три яйца, сыр, зелень",          450,  FoodCategory.BREAKFAST,   200),
        MenuItem(3,  "Блины со сметаной",    "Тонкие блины, 5 шт.",            400,  FoodCategory.BREAKFAST,   300),
        MenuItem(4,  "Сырники",              "Со сметаной и вареньем",         420,  FoodCategory.BREAKFAST,   280),

        // Супы
        MenuItem(5,  "Борщ",                "Традиционный, со сметаной",       450,  FoodCategory.SOUP,        350),
        MenuItem(6,  "Уха",                 "Из свежей рыбы",                  550,  FoodCategory.SOUP,        350),
        MenuItem(7,  "Солянка",             "Мясная, с оливками",              500,  FoodCategory.SOUP,        300),

        // Основные блюда
        MenuItem(8,  "Стейк из говядины",   "Медиум, с гарниром",             1800, FoodCategory.MAIN_COURSE, 300),
        MenuItem(9,  "Котлеты по-киевски",  "2 шт., с картофелем",            750,  FoodCategory.MAIN_COURSE, 400),
        MenuItem(10, "Лосось запечённый",   "С овощами-гриль",                950,  FoodCategory.MAIN_COURSE, 350),
        MenuItem(11, "Паста карбонара",     "С беконом и пармезаном",         680,  FoodCategory.MAIN_COURSE, 320),

        // Салаты
        MenuItem(12, "Цезарь с курицей",    "Классический",                    550,  FoodCategory.SALAD,       250),
        MenuItem(13, "Оливье",              "Домашний рецепт",                 400,  FoodCategory.SALAD,       200),
        MenuItem(14, "Греческий",           "Фета, маслины, свежие овощи",    480,  FoodCategory.SALAD,       220),

        // Десерты
        MenuItem(15, "Тирамису",            "Классическое",                    450,  FoodCategory.DESSERT,     150),
        MenuItem(16, "Чизкейк",             "Нью-Йоркский стиль",              400,  FoodCategory.DESSERT,     180),
        MenuItem(17, "Мороженое",           "3 шарика на выбор",               300,  FoodCategory.DESSERT,     200),

        // Напитки
        MenuItem(18, "Кофе американо",      "Двойной, 300 мл",                200,  FoodCategory.DRINK,       300),
        MenuItem(19, "Чай травяной",        "5 видов на выбор",                180,  FoodCategory.DRINK,       400),
        MenuItem(20, "Свежевыжатый сок",    "Апельсин / яблоко / морковь",    350,  FoodCategory.DRINK,       250),
        MenuItem(21, "Вода минеральная",    "Газ / без газа, 0.5 л",          120,  FoodCategory.DRINK,       500)
    )
}
